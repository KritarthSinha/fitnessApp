package com.project.fitness_app.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.fitness_app.DTO.AIRequestDTO;
import com.project.fitness_app.DTO.AIResponseDTO;
import com.project.fitness_app.models.Recommendation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AIService implements AIServiceInterface{
    @Value("${groq.api-key}")
    private String apiKey;

    private final WebClient.Builder webClientBuilder ;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public AIResponseDTO generateAIRecommendation(AIRequestDTO dto) {

        String prompt = buildPrompt(dto);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.1-8b-instant",
                "messages", List.of(
                        Map.of("role", "system",
                                "content", "You are a professional fitness coach. Return only valid JSON."),
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.7
        );

        Map response = webClientBuilder.build()
                .post()
                .uri("https://api.groq.com/openai/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        response1 -> response1.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Groq Error: " + body))
                )
                .bodyToMono(Map.class)
                .block();

        return parseResponse(response);
    }

    private String buildPrompt(AIRequestDTO dto) {

        return """
                User Details:
                Age: %d
                Gender: %s
                Activity: %s
                Additional Metrics: %s

                Generate:
                1. recommendation (string)
                2. improvements (array)
                3. suggestions (array)
                4. safety (array)

                Return ONLY raw JSON.
                Do NOT include markdown.
                Do NOT include explanations.
                All arrays must contain ONLY strings.
                {
                  "recommendation": "...",
                  "improvements": [],
                  "suggestions": [],
                  "safety": []
                }
                """.formatted(
                dto.getAge(),
                dto.getGender(),
                dto.getActivityType(),
                dto.getAdditionalMetrices()
        );
    }

    private AIResponseDTO parseResponse(Map response) {

        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.get("choices");

        Map<String, Object> message =
                (Map<String, Object>) choices.get(0).get("message");

        String content = (String) message.get("content");

        //  REMOVE MARKDOWN
        content = content.replace("```json", "")
                .replace("```", "")
                .trim();

        try {
            return objectMapper.readValue(content, AIResponseDTO.class);
        } catch (Exception e) {
            System.out.println("RAW AI OUTPUT: " + content); // DEBUG
            throw new RuntimeException("Failed to parse Groq response", e);
        }
    }

}
