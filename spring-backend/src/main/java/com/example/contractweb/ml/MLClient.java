package com.example.contractweb.ml;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Component
public class MLClient {

    private final RestTemplate rest = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public String send(String text) throws Exception {

        String url = "http://127.0.0.1:5000/analyze_ml";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> payload = new HashMap<>();
        payload.put("text", text);

        String jsonBody = mapper.writeValueAsString(payload);

        HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

        return rest.postForObject(url, request, String.class);
    }
}
