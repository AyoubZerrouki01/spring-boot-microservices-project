package com.isga.aimoduleservice.controllers;

import com.isga.aimoduleservice.services.HuggingFaceService;
import com.isga.aimoduleservice.entities.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final HuggingFaceService aiService;

    public AIController(HuggingFaceService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate")
    public String generate(@RequestBody String prompt) {
        return aiService.generateText(prompt);
    }

    @PostMapping("/generateModule")
    public Module generateModule(@RequestBody String prompt) throws Exception {

        String response = aiService.generateText(prompt);

        ObjectMapper mapper = new ObjectMapper();

        JsonNode root = mapper.readTree(response);
        String text = root.get("candidates").get(0)
                .get("content").get("parts").get(0)
                .get("text").asText();

        text = text.replace("```json", "").replace("```", "").trim();

        return mapper.readValue(text, Module.class);
    }
}
