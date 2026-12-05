package com.code.review.service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class KnowledgeService {
 private final JdbcTemplate jdbc;
 public KnowledgeService(JdbcTemplate jdbc) { this.jdbc=jdbc; }
 public String retrieve(String query) {
  List<String> rows=jdbc.query("select content from knowledge_document where to_tsvector('english',title||' '||content) @@ websearch_to_tsquery('english',?) order by ts_rank(to_tsvector('english',title||' '||content),websearch_to_tsquery('english',?)) desc limit 5",(rs,n)->rs.getString(1),query,query);
  return rows.isEmpty() ? "No matching guidelines found." : String.join("\n---\n",rows);
 }
}