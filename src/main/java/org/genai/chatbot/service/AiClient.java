package org.genai.chatbot.service;

import org.genai.chatbot.payload.ChatResponse;
import org.genai.chatbot.payload.Message;

import java.io.IOException;
import java.util.List;

public interface AiClient {

    ChatResponse chat(List<Message> message) throws IOException, InterruptedException;
}
