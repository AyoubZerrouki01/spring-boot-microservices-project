package com.isga.aimoduleservice.services;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HuggingFaceService {

    private final String API_KEY = "AIzaSyAwZbvLbZsgOFdSED1cb6-ZTpcEPCsPwJE";

    private final String API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;

    public String generateText(String prompt) {

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String safePrompt = prompt.replace("\"", "\\\"");

        String body = """
{
  "contents": [
    {
      "parts": [
        { "text": "%s" }
      ]
    }
  ]
}
""".formatted(safePrompt);


        HttpEntity<String> request = new HttpEntity<>(body, headers);

        return restTemplate.postForObject(API_URL, request, String.class);
    }
}
