package org.genai.chatbot.payload;

import java.util.List;

public record ChatRequest(String model, List<Message> messages) {
}
