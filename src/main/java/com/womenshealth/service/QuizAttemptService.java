package com.womenshealth.service;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QuizAttemptService {

    private final JdbcTemplate jdbcTemplate;

    public QuizAttemptService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void createTable() {
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS quiz_attempts (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                student_email TEXT NOT NULL,
                topic TEXT NOT NULL,
                difficulty TEXT NOT NULL,
                score INTEGER NOT NULL,
                total_questions INTEGER NOT NULL,
                percentage REAL NOT NULL,
                completed_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY(student_email) REFERENCES users(email)
            )
        """);
    }

    public void saveAttempt(
            String email,
            String topic,
            String difficulty,
            int score,
            int total) {

        double percentage = (score * 100.0) / total;

        jdbcTemplate.update("""
            INSERT INTO quiz_attempts
            (student_email, topic, difficulty, score,
             total_questions, percentage)
            VALUES (?, ?, ?, ?, ?, ?)
            """,
            email, topic, difficulty, score, total, percentage);
    }

    public List<Map<String, Object>> getAttempts(String email) {
        return jdbcTemplate.queryForList("""
            SELECT id, topic, difficulty, score,
                   total_questions, percentage, completed_at
            FROM quiz_attempts
            WHERE student_email = ?
            ORDER BY id DESC
            """, email);
    }

    public List<Map<String, Object>> getBestScores(String email) {
        return jdbcTemplate.queryForList("""
            SELECT topic, difficulty,
                   MAX(percentage) AS best_percentage
            FROM quiz_attempts
            WHERE student_email = ?
            GROUP BY topic, difficulty
            ORDER BY topic, difficulty
            """, email);
    }

    public Map<String, Object> getAttempt(String email, int id) {
        List<Map<String, Object>> results = jdbcTemplate.queryForList("""
            SELECT a.*, u.full_name
            FROM quiz_attempts a
            JOIN users u ON u.email = a.student_email
            WHERE a.id = ? AND a.student_email = ?
            """, id, email);

        return results.isEmpty() ? null : results.get(0);
    }
}