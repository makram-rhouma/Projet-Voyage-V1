package com.voyages.matching.ai;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class AiClient {
  private final RestTemplate restTemplate;
  private final String baseUrl;

  public AiClient(RestTemplate restTemplate, String aiBaseUrl) {
    this.restTemplate = restTemplate;
    this.baseUrl = aiBaseUrl;
  }

  @SuppressWarnings("unchecked")
  public List<Map<String, Object>> matchVoyage(String voyageId) {
    String url = baseUrl + "/api/match?voyageId=" + voyageId;
    return restTemplate.getForObject(url, List.class);
  }

  public Map<String, Object> reindex() {
    String url = baseUrl + "/api/reindex";
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    return restTemplate.postForObject(url, new HttpEntity<>("{}", headers), Map.class);
  }

  public Map<String, Object> chat(String prompt) {
    String url = baseUrl + "/api/chat";
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    String body = String.format("{\"prompt\": %s}", com.fasterxml.jackson.databind.json.JsonMapper.builder().build().valueToTree(prompt).toString());
    return restTemplate.postForObject(url, new HttpEntity<>(body, headers), Map.class);
  }
}
