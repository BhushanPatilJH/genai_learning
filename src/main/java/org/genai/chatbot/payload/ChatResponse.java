package org.genai.chatbot.payload;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ChatResponse(
        String model,
        Usage usage,
        Choice[] choices
) {
}
