package com.womenshealth.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService implements ContentManager {

    private final JdbcTemplate jdbcTemplate;

    public ArticleService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addContent(String title, String description) {
        String sql = """
                INSERT INTO articles (title, description)
                VALUES (?, ?)
                """;

        jdbcTemplate.update(sql, title, description);
    }

    @Override
    public List<String> getAllContent() {
        String sql = """
                SELECT title, description
                FROM articles
                ORDER BY id DESC
                """;

        return jdbcTemplate.query(
                sql,
                (resultSet, rowNumber) ->
                        resultSet.getString("title") + " - "
                        + resultSet.getString("description")
        );
    }

    @Override
public void deleteContent(String title) {

    String sql = "DELETE FROM articles WHERE title = ?";

    int deletedRows = jdbcTemplate.update(sql, title);

    System.out.println("Articles deleted: " + deletedRows);
}
}