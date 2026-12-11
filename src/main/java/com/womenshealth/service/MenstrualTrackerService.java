package com.womenshealth.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class MenstrualTrackerService {

    private final JdbcTemplate jdbcTemplate;

    public MenstrualTrackerService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveRecord(String email, LocalDate startDate,
                           int cycleLength, String symptoms) {

        if (startDate == null || startDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Please enter a valid period start date.");
        }

        if (cycleLength < 15 || cycleLength > 60) {
            throw new IllegalArgumentException("Cycle length must be between 15 and 60 days.");
        }

        if (symptoms != null && symptoms.length() > 500) {
            throw new IllegalArgumentException("Symptoms must be within 500 characters.");
        }

        String sql = """
            INSERT INTO menstrual_records
            (student_email, period_start_date, cycle_length, symptoms)
            VALUES (?, ?, ?, ?)
            ON CONFLICT(student_email, period_start_date)
            DO UPDATE SET
                cycle_length = excluded.cycle_length,
                symptoms = excluded.symptoms
            """;

        jdbcTemplate.update(sql,
                email,
                startDate.toString(),
                cycleLength,
                symptoms == null ? "" : symptoms.trim());
    }

    public List<Map<String, Object>> getRecords(String email) {
        return jdbcTemplate.queryForList(
            """
            SELECT id, period_start_date, cycle_length, symptoms
            FROM menstrual_records
            WHERE student_email = ?
            ORDER BY period_start_date DESC
            """,
            email
        );
    }

    public void deleteRecord(int id, String email) {
        jdbcTemplate.update(
            "DELETE FROM menstrual_records WHERE id = ? AND student_email = ?",
            id, email
        );
    }

}