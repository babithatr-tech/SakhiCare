package com.womenshealth.service;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ArrayList;

@Service
public class AwarenessService {

    private final JdbcTemplate jdbc;

    private static final List<String> CATEGORIES = Arrays.asList(
        "Menstrual Health",
        "PCOS",
        "Hygiene",
        "Nutrition",
        "Mental Well-being"
    );

    public AwarenessService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Add new columns safely to an existing database.
    @PostConstruct
    public void initializeQuestionFeatures() {
        Set<String> columns = new HashSet<>();

        List<Map<String, Object>> info =
            jdbc.queryForList("PRAGMA table_info(anonymous_questions)");

        for (Map<String, Object> column : info) {
            columns.add(String.valueOf(column.get("name")));
        }

        if (!columns.contains("category")) {
            jdbc.execute(
                "ALTER TABLE anonymous_questions " +
                "ADD COLUMN category TEXT DEFAULT 'Menstrual Health'"
            );
        }

        if (!columns.contains("moderation_status")) {
            jdbc.execute(
                "ALTER TABLE anonymous_questions " +
                "ADD COLUMN moderation_status TEXT DEFAULT 'PENDING'"
            );
        }

        if (!columns.contains("helpful_count")) {
            jdbc.execute(
                "ALTER TABLE anonymous_questions " +
                "ADD COLUMN helpful_count INTEGER DEFAULT 0"
            );
        }

        jdbc.execute("""
            CREATE TABLE IF NOT EXISTS anonymous_question_votes (
                question_id INTEGER NOT NULL,
                voter_token TEXT NOT NULL,
                created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                PRIMARY KEY (question_id, voter_token)
            )
        """);
    }

    public List<String> getCategories() {
        return CATEGORIES;
    }

    // Keep existing FAQ functionality.
    public List<Map<String, Object>> getFaqs() {
        return jdbc.queryForList(
            "SELECT * FROM faqs ORDER BY id"
        );
    }

    public void addFaq(String question, String answer) {
        jdbc.update(
            "INSERT INTO faqs(question, answer) VALUES (?, ?)",
            question.trim(), answer.trim()
        );
    }

    // Submit a question anonymously.
    public void submitAnonymousQuestion(String question) {
        submitAnonymousQuestion(question, "Menstrual Health");
    }

    public void submitAnonymousQuestion(
            String question, String category) {

        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException(
                "Please enter your question."
            );
        }

        if (question.length() > 2000) {
            throw new IllegalArgumentException(
                "Question must be under 2000 characters."
            );
        }

        if (!CATEGORIES.contains(category)) {
            throw new IllegalArgumentException(
                "Please select a valid category."
            );
        }

        jdbc.update("""
            INSERT INTO anonymous_questions
            (question, category, moderation_status)
            VALUES (?, ?, 'PENDING')
        """, question.trim(), category);
    }

    // Questions visible to students: approved questions only.
    public List<Map<String, Object>> getStudentQuestions(
            String search, String category, String filter) {

        StringBuilder sql = new StringBuilder("""
            SELECT * FROM anonymous_questions
            WHERE moderation_status = 'APPROVED'
        """);

        List<Object> params = new ArrayList<>();

        if (search != null && !search.isBlank()) {
            sql.append(" AND (question LIKE ? OR response LIKE ?)");
            String term = "%" + search.trim() + "%";
            params.add(term);
            params.add(term);
        }

        if (category != null && !category.isBlank()
                && !"All".equals(category)
                && CATEGORIES.contains(category)) {
            sql.append(" AND category = ?");
            params.add(category);
        }

        if ("answered".equalsIgnoreCase(filter)) {
            sql.append(" AND response IS NOT NULL AND TRIM(response) <> ''");
        } else if ("unanswered".equalsIgnoreCase(filter)) {
            sql.append(" AND (response IS NULL OR TRIM(response) = '')");
        }

        sql.append(" ORDER BY submitted_at DESC");

        return jdbc.queryForList(sql.toString(), params.toArray());
    }

    // Most helpful approved questions.
    public List<Map<String, Object>> getMostHelpfulQuestions() {
        return jdbc.queryForList("""
            SELECT * FROM anonymous_questions
            WHERE moderation_status = 'APPROVED'
            ORDER BY helpful_count DESC, submitted_at DESC
            LIMIT 5
        """);
    }

    // Admin sees every question, including pending and rejected ones.
    public List<Map<String, Object>> getAdminQuestions() {
        return jdbc.queryForList("""
            SELECT * FROM anonymous_questions
            ORDER BY
                CASE moderation_status
                    WHEN 'PENDING' THEN 1
                    WHEN 'APPROVED' THEN 2
                    ELSE 3
                END,
                submitted_at DESC
        """);
    }

    public void approveQuestion(int id) {
        jdbc.update("""
            UPDATE anonymous_questions
            SET moderation_status = 'APPROVED'
            WHERE id = ?
        """, id);
    }

    public void rejectQuestion(int id) {
        jdbc.update("""
            UPDATE anonymous_questions
            SET moderation_status = 'REJECTED'
            WHERE id = ?
        """, id);
    }

    public void answerQuestion(int id, String response) {
        jdbc.update("""
            UPDATE anonymous_questions
            SET response = ?, status = 'ANSWERED'
            WHERE id = ? AND moderation_status = 'APPROVED'
        """, response.trim(), id);
    }

    // One helpful vote per browser session.
    public void voteHelpful(int questionId, String voterToken) {
        int inserted = jdbc.update("""
            INSERT OR IGNORE INTO anonymous_question_votes
            (question_id, voter_token)
            SELECT id, ?
            FROM anonymous_questions
            WHERE id = ? AND moderation_status = 'APPROVED'
        """, voterToken, questionId);

        if (inserted > 0) {
            jdbc.update("""
                UPDATE anonymous_questions
                SET helpful_count = helpful_count + 1
                WHERE id = ? AND moderation_status = 'APPROVED'
            """, questionId);
        }
    }

    // Retained for compatibility with any older controller.
    public List<Map<String, Object>> getSubmittedQuestions() {
        return getAdminQuestions();
    }
}