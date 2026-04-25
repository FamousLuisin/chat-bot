package com.noki.chat.services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.noki.chat.dto.AiResponse;
import com.noki.chat.dto.ChatDto;

import tools.jackson.databind.ObjectMapper;

@Service
public class ChatService {
    
    @Value("${chat.api.key}")
    private String apiKey;

    @Autowired
    private ObjectMapper objectMapper;
    
    public ChatDto chatResponseWithoutInterface(String message) throws Exception {
        String json = String.format(
            """
                {
                "model": "gpt-4o-mini",
                "messages": [
                    {"role": "user", "content": "%s"}
                ]
                }
            """, message);
        
        HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://api.openai.com/v1/chat/completions"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();

        HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        
        AiResponse aiResponse = objectMapper.readValue(httpResponse.body(), AiResponse.class);

        return new ChatDto(aiResponse.choices.get(0).message.content);
    }
}
