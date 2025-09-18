package com.ss.basiccb.Basic.ChatBot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class GPTService {

    @Value("${huggingface.api.key}")
    private String apiKey;

    @Value("${huggingface.model}")
    private String model;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String getGPTResponse(String userMessage) {
        try {
            String safeMessage = userMessage.replace("\"", "\\\"").replace("\n", "\\n");
            String requestBody = "{ \"inputs\": \"" + safeMessage + "\" }";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api-inference.huggingface.co/models/" + model))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Hugging Face API Status: " + response.statusCode());
            System.out.println("Response Body: " + response.body());

            if (response.statusCode() != 200) {
                return "Bot: Sorry, I can't respond right now. (API error: " + response.statusCode() + ")";
            }

            JsonNode root = objectMapper.readTree(response.body());
            if (root.isArray() && root.size() > 0 && root.get(0).has("generated_text")) {
                return root.get(0).get("generated_text").asText();
            }

            return "Bot: Sorry, I can't respond right now. (No generated text)";

        } catch (Exception e) {
            e.printStackTrace();
            return "Bot: Sorry, I can't respond right now. (Exception: " + e.getMessage() + ")";
        }
    }
}
