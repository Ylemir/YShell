package ai.ylem.yshell.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

@Data
public class OpenAIChatCompletionResponse {

    private String id;
    private String object;
    private long created;
    private String model;
    private List<Choice> choices;
    private Usage usage;

    @Data
    public static class Choice {

        private int index;
        private Message delta; // 流式响应使用 delta
        private Message message; // 完整响应使用 message
        private String finishReason;
    }

    @Data
    public static class Message {

        private String role;
        private String content;

        @JsonProperty("function_call")
        private Object functionCall;
    }

    @Data
    public static class Usage {

        @JsonProperty("prompt_tokens")
        private int promptTokens;

        @JsonProperty("completion_tokens")
        private int completionTokens;

        @JsonProperty("total_tokens")
        private int totalTokens;
    }
}