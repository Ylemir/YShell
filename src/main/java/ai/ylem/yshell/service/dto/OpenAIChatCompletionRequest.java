package ai.ylem.yshell.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class OpenAIChatCompletionRequest {

    private String model;
    private List<Message> messages;
    private double temperature;

    @JsonProperty("stream")
    private boolean stream;

    @Data
    @Builder
    @AllArgsConstructor
    public static class Message {

        private String role;
        private String content;
    }
}