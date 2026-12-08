package org.genai.chatbot.payload;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Usage(
        int prompt_tokens,
        int completion_tokens,
        int total_tokens
) {
}
