package com.code.review.service;
import com.code.review.config.AppProperties;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;
@Component
public class LlmClient {
 private final RestClient client; private final AppProperties props;
 public LlmClient(RestClient.Builder builder, AppProperties props) {
  this.props=props; this.client=builder.baseUrl(props.llm().baseUrl()).defaultHeader("Authorization","Bearer "+props.llm().apiKey()).build();
 }
 public String complete(String system, String prompt) {
  Map<String,Object> body=Map.of("model",props.llm().model(),"temperature",0.1,"messages",List.of(Map.of("role","system","content",system),Map.of("role","user","content",prompt)));
  JsonNode response=client.post().uri("/chat/completions").contentType(MediaType.APPLICATION_JSON).body(body).retrieve().body(JsonNode.class);
  if(response==null || response.path("choices").isEmpty()) throw new IllegalStateException("LLM returned an empty response");
  return response.path("choices").get(0).path("message").path("content").asText();
 }
}