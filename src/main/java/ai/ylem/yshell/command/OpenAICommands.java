package ai.ylem.yshell.command;

import ai.ylem.yshell.service.OpenAIService;
import ai.ylem.yshell.service.dto.OpenAIChatCompletionRequest;
import ai.ylem.yshell.theme.ThemeStyle;
import jakarta.validation.constraints.NotBlank;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.NonBlockingReader;
import org.jline.utils.Signals;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.annotation.Argument;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OpenAICommands {

    private final OpenAIService openAIService;

    private final ThemeStyle themeStyle;

    private final Terminal terminal;

    // 存储对话历史
    private final List<OpenAIChatCompletionRequest.Message> conversationHistory = new ArrayList<>();

    @Command(name = "chat", description = "Chat with OpenAI")
    public String chat(
        @Argument(index = 0, description = "Message to send to OpenAI") @NotBlank String message,
        CommandContext ctx) {
        // 将用户消息添加到对话历史
        conversationHistory.add(new OpenAIChatCompletionRequest.Message("user", message));
        StringBuilder responseBuilder = new StringBuilder();
        CompletableFuture<Void> chatFuture = new CompletableFuture<>();
        Object sh = Signals.register("INT", () -> chatFuture.cancel(true));
        try {
            // 创建一个非阻塞的输入流，读取用户按键
            NonBlockingReader reader = terminal.reader();
            CompletableFuture.runAsync(() -> {
                while (!chatFuture.isDone()) {
                    int c = 0;
                    try {
                        c = reader.read(1000);
                    } catch (IOException ignored) {
                    }
                    // 如果用户按下ESC键，则取消对话
                    if (c == 27) {
                        chatFuture.cancel(true);
                        return;
                    }
                }
            });

            // 发送流式请求
            openAIService.sendStreamingRequestWithMessages(conversationHistory, content -> {
                if (chatFuture.isCancelled()) {
                    throw new RuntimeException("User interrupt");
                }
                // 使用主题风格输出AI回复内容
                AttributedStyle contentStyle = themeStyle.listValue();
                AttributedString styledContent = new AttributedString(content, contentStyle);
                ctx.outputWriter().print(styledContent.toAnsi());
                ctx.outputWriter().flush();
                responseBuilder.append(content);
            }, () -> {
                ctx.outputWriter().println();
                ctx.outputWriter().flush();
                // 将AI的回复添加到对话历史
                String fullResponse = responseBuilder.toString();
                if (!fullResponse.isEmpty()) {
                    conversationHistory.add(
                        new OpenAIChatCompletionRequest.Message("assistant", fullResponse));
                }
                chatFuture.complete(null);
            }, throwable -> {
                if (chatFuture.isCancelled()) {
                    chatFuture.complete(null);
                } else {
                    // 使用主题风格输出错误信息
                    AttributedStyle errorStyle = themeStyle.listLevelError();
                    AttributedString errorMessage = new AttributedStringBuilder()
                        .style(errorStyle).append("\nError: ").append(throwable.getMessage())
                        .toAttributedString();
                    ctx.outputWriter().print(errorMessage.toAnsi());
                    ctx.outputWriter().flush();
                    chatFuture.completeExceptionally(throwable);
                }
            });
            chatFuture.get();
        } catch (CancellationException e) {
            return new AttributedStringBuilder()
                .style(themeStyle.listLevelWarn())
                .append("\nChat interrupted by user.")
                .toAttributedString().toAnsi();
        } catch (Exception e) {
            // 使用主题风格输出错误信息
            AttributedStyle errorStyle = themeStyle.listLevelError();
            return new AttributedStringBuilder()
                .style(errorStyle).append("\nError occurred while communicating with OpenAI: ")
                .append(e.getMessage())
                .toAttributedString().toAnsi();
        } finally {
            Signals.unregister("INT", sh);
        }
        return System.lineSeparator();
    }

    @Command(name = "chat clear", description = "Clear the conversation history")
    public String clearChatHistory() {
        conversationHistory.clear();
        // 使用主题风格输出成功信息
        AttributedStyle successStyle = themeStyle.listLevelInfo();
        return new AttributedStringBuilder()
            .style(successStyle)
            .append("Conversation history cleared.")
            .toAttributedString().toAnsi();
    }

    @Command(name = "chat history", description = "Show the current conversation history")
    public String showChatHistory() {
        if (conversationHistory.isEmpty()) {
            // 使用主题风格输出空历史信息
            AttributedStyle infoStyle = themeStyle.listLevelInfo();
            return new AttributedStringBuilder()
                .style(infoStyle)
                .append("Conversation history is empty.")
                .toAttributedString().toAnsi();
        }

        AttributedStringBuilder historyBuilder = new AttributedStringBuilder();
        for (OpenAIChatCompletionRequest.Message msg : conversationHistory) {
            // 为不同的角色使用不同的样式
            if (msg.getRole().equals("user")) {
                historyBuilder.style(themeStyle.listKey())
                    .append("[User] ");
                historyBuilder.style(themeStyle.value())
                    .append(msg.getContent())
                    .append("\n");
            } else if (msg.getRole().equals("assistant")) {
                historyBuilder.style(themeStyle.listValue())
                    .append("[Assistant] ");
                historyBuilder.style(themeStyle.highlight())
                    .append(msg.getContent())
                    .append("\n");
            } else {
                historyBuilder.style(themeStyle.listValue()).append("[").append(msg.getRole())
                    .append("] ")
                    .append(msg.getContent())
                    .append("\n");
            }
        }
        return historyBuilder.toAttributedString().toAnsi();
    }
}