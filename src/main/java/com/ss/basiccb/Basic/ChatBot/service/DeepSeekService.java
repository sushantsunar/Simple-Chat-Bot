package com.ss.basiccb.Basic.ChatBot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

@Service
public class DeepSeekService {

    @Value("${openrouter.api.key}")
    private String apiKey;

    @Value("${openrouter.api.url}")
    private String apiUrl;

    public String askDeepSeek(String message) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey);

            String body = String.format("{\"model\": \"deepseek-chat-v3.1:free\", \"input\": \"%s\"}", message);

            HttpEntity<String> request = new HttpEntity<>(body, headers);

            // First get response as String
            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);

            // Convert JSON string to Map
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = mapper.readValue(response.getBody(), Map.class);

            // Extract output
            if (map.containsKey("output")) {
                Object outputObj = ((java.util.List) map.get("output")).get(0);
                Map outputMap = (Map) outputObj;
                return outputMap.get("content").toString();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "DeepSeek did not respond properly.";
    }
}
