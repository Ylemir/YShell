package ai.ylem.yshell.service;

import ai.ylem.yshell.config.OpenAIConfig;
import ai.ylem.yshell.service.dto.OpenAIChatCompletionRequest;
import ai.ylem.yshell.service.dto.OpenAIChatCompletionResponse;
import ai.ylem.yshell.util.HttpClientUtils;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OpenAIService {

    private final OpenAIConfig openAIConfig;

    private final ObjectMapper objectMapper;

    /**
     * 发送流式请求到 OpenAI API
     *
     * @param prompt     用户输入的提示
     * @param onResponse 接收响应内容的回调函数
     * @param onComplete 完成时的回调函数
     * @param onError    错误时的回调函数
     */
    public void sendStreamingRequest(String prompt, Consumer<String> onResponse,
        Runnable onComplete, Consumer<Throwable> onError) {
        // 创建包含单个用户消息的消息列表
        OpenAIChatCompletionRequest.Message message = OpenAIChatCompletionRequest.Message.builder()
            .role("user").content(prompt).build();
        sendStreamingRequestWithMessages(Collections.singletonList(message), onResponse, onComplete,
            onError);
    }

    public void sendStreamingRequestWithMessages(List<OpenAIChatCompletionRequest.Message> messages,
        Consumer<String> onResponse,
        Runnable onComplete, Consumer<Throwable> onError) {
        String apiKey = openAIConfig.getApiKey();
        String url = openAIConfig.getBaseUrl() + "/chat/completions";
        String model = openAIConfig.getModel();
        double temperature = openAIConfig.getTemperature();

        // 构造请求体
        OpenAIChatCompletionRequest requestDto = OpenAIChatCompletionRequest.builder().model(model)
            .messages(messages).temperature(temperature).stream(true)
            .build();

        String jsonBody;
        try {
            jsonBody = objectMapper.writeValueAsString(requestDto);
        } catch (JacksonException e) {
            if (onError != null) {
                onError.accept(e);
            }
            return;
        }

        try (HttpClient client = HttpClientUtils.create()) {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody)).build();

            // 发送请求并处理流式响应
            client.sendAsync(request, HttpResponse.BodyHandlers.ofLines()).thenAccept(response -> {
                try (Stream<String> lines = response.body()) {
                    lines.forEach(line -> {
                        // OpenAI 的 SSE 格式以 "data:" 开头
                        if (line.startsWith("data:")) {
                            String data = line.substring(5).trim();

                            // 如果收到 [DONE]，说明流结束了
                            if (data.equals("[DONE]")) {
                                if (onComplete != null) {
                                    onComplete.run();
                                }
                                return;
                            }
                            parseAndHandleResponse(data, onResponse);
                        }
                    });
                }
            }).exceptionally(throwable -> {
                if (onError != null) {
                    onError.accept(throwable);
                }
                return null;
            });
        } catch (Exception e) {
            if (onError != null) {
                onError.accept(e);
            }
        }
    }

    private void parseAndHandleResponse(String jsonData, Consumer<String> onResponse) {
        if (jsonData.isEmpty()) {
            return;
        }

        // 使用 Jackson 反序列化 JSON 数据
        OpenAIChatCompletionResponse response = objectMapper.readValue(jsonData,
            OpenAIChatCompletionResponse.class);

        // 处理响应数据
        if (response.getChoices() != null && !response.getChoices().isEmpty()) {
            for (OpenAIChatCompletionResponse.Choice choice : response.getChoices()) {
                OpenAIChatCompletionResponse.Message delta = choice.getDelta();
                if (delta != null && delta.getContent() != null) {
                    String content = delta.getContent();
                    if (onResponse != null) {
                        onResponse.accept(content);
                    }
                }
            }
        }
    }
}