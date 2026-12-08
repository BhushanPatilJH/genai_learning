package org.genai.chatbot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.genai.chatbot.Constant.AIConstant;
import org.genai.chatbot.payload.ChatRequest;
import org.genai.chatbot.payload.ChatResponse;
import org.genai.chatbot.payload.Message;
import org.genai.chatbot.service.AiClient;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

public class OpenAiClient implements AiClient {

    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public OpenAiClient(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public ChatResponse chat(List<Message> message) throws IOException, InterruptedException {

        ChatRequest chatRequest = generateChatRequest(message);
        HttpResponse<String> httpResponse = sendHttpRequest(chatRequest);

        return validateAndParseHttpResponse(httpResponse);
    }

    private ChatResponse validateAndParseHttpResponse(HttpResponse<String> httpResponse) {
        if (httpResponse.statusCode() >= 200 && httpResponse.statusCode() < 300) {
            try {
                return objectMapper.readValue(httpResponse.body(), ChatResponse.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to parse response: " + e.getMessage(), e);
            }
        } else {
            throw new RuntimeException("Request failed with status code: " + httpResponse.statusCode() + ", body: " + httpResponse.body());
        }
    }

    private HttpResponse<String> sendHttpRequest(ChatRequest chatRequest) throws IOException, InterruptedException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(AIConstant.OPENAI_API_URL))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(chatRequest)))
                .build();
        return httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }

    private ChatRequest generateChatRequest(List<Message> message) {
        return new ChatRequest(AIConstant.MODEL, message);
    }
}
