package com.womenshealth.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MythFactService {

    private final JdbcTemplate jdbc;

    public MythFactService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Map<String, Object>> getAll() {

        // Add starter content only when the table is empty
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM myths_facts",
            Integer.class
        );

        if (count != null && count == 0) {
            addDefaultFacts();
        }

        return jdbc.queryForList(
            "SELECT * FROM myths_facts ORDER BY id DESC"
        );
    }

    private void addDefaultFacts() {

        add("You should not exercise during periods.",
            "Gentle exercise is generally safe during periods. Choose what feels comfortable.",
            "Menstrual Health");

        add("Period blood is dirty or impure.",
            "Menstrual blood is a normal mixture of blood and uterine tissue. Periods are a natural body process.",
            "Menstrual Health");

        add("PCOS means a person cannot become pregnant.",
            "Many people with PCOS can become pregnant. Fertility experiences differ, and medical support can help when needed.",
            "PCOS");

        add("PCOD and PCOS are always two completely different diseases.",
            "PCOD is a commonly used term, while PCOS is the recognised medical term for a hormonal condition. The terms are often used interchangeably in everyday discussions.",
            "PCOS");

        add("All breast lumps are cancer.",
            "Many breast lumps are non-cancerous. However, a new lump or unusual breast change should be checked by a healthcare professional.",
            "Breast Health");

        add("Anaemia always causes obvious symptoms.",
            "Anaemia may cause tiredness, weakness, dizziness or breathlessness, but some people have few noticeable symptoms. A blood test can help identify it.",
            "Anaemia");

        add("Severe period pain is something everyone must tolerate.",
            "Severe or disruptive period pain should not be ignored. It can sometimes be associated with conditions such as endometriosis.",
            "Endometriosis");

        add("Talking about mental health means someone is weak.",
            "Mental health is an important part of overall health. Asking for support is a positive step, not a weakness.",
            "Mental Health");

        add("The vagina needs internal washing to stay clean.",
            "The vagina is self-cleaning. Gentle washing of the external genital area with water is generally sufficient.",
            "Personal Hygiene");

        add("A person cannot get an STI if they have no symptoms.",
            "Some sexually transmitted infections may not cause noticeable symptoms. Appropriate testing and safer sexual practices are important.",
            "Reproductive Health");

        add("Pregnancy can happen only if it is the first sexual experience.",
            "Pregnancy can occur during any sexual experience involving sperm reaching an egg, including the first time.",
            "Reproductive Health");

        add("Every person has the same menstrual cycle length.",
            "Cycle length can vary between individuals and sometimes from one cycle to another.",
            "Menstrual Health");
    }

    public void add(String myth, String fact, String category) {

        if (myth == null || myth.isBlank()
                || fact == null || fact.isBlank()
                || category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                "All fields are required."
            );
        }

        jdbc.update(
            "INSERT INTO myths_facts(myth, fact, category) VALUES (?, ?, ?)",
            myth.trim(), fact.trim(), category.trim()
        );
    }

    public void delete(int id) {
        jdbc.update(
            "DELETE FROM myths_facts WHERE id = ?",
            id
        );
    }
}