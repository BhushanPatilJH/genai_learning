package org.genai.chatbot;

import org.genai.chatbot.payload.ChatResponse;
import org.genai.chatbot.payload.Message;
import org.genai.chatbot.service.AiClient;
import org.genai.chatbot.service.impl.OpenAiClient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        List<Message> messages = new ArrayList<>();
        String apiKey = System.getenv("API_KEY");
        AiClient aiClient = new OpenAiClient(apiKey);
        System.out.println("============================================================================ ");
        System.out.println("                    Welcome to GenAI ChatBot");
        System.out.println("============================================================================ ");

        messages.add(new Message("system", "You are a helpful assistant for java. only answer java related questions. If the question is not related to java, politely make joke related to java."));
        while(true)
        {
            System.out.println("Please enter your query (or type 'exit' to quit): ");
            String userInput = scanner.nextLine();
            if(userInput.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the chatbot. Goodbye!");
                break;
            }
            messages.add(new Message("user", userInput));

            ChatResponse chat = aiClient.chat(messages);

            System.out.println("chatbot: " + Arrays.stream(chat.choices()).findFirst().orElseThrow().message().content());


        }
    }
}
