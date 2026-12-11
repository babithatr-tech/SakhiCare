package com.womenshealth.service;

import com.womenshealth.model.QuizQuestion;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    private final List<QuizQuestion> questionBank = List.of(

        new QuizQuestion("How often should a sanitary pad generally be changed?",
            new String[]{"Every 1-2 hours", "Every 4-6 hours", "Once a day", "Only when full"}, 1),

        new QuizQuestion("Which nutrient helps prevent iron-deficiency anaemia?",
            new String[]{"Vitamin C", "Calcium", "Iron", "Vitamin D"}, 2),

        new QuizQuestion("Which is a healthy daily hygiene practice?",
            new String[]{"Avoid washing hands", "Wash hands regularly", "Wear unwashed clothes", "Avoid bathing"}, 1),

        new QuizQuestion("What should you do about unusual menstrual changes?",
            new String[]{"Ignore them", "Consult a healthcare professional", "Stop eating", "Avoid water"}, 1),

        new QuizQuestion("Which food is a source of iron?",
            new String[]{"Spinach", "Candy", "Soft drinks", "Chips"}, 0),

        new QuizQuestion("What is menstruation?",
            new String[]{"A digestive process", "The shedding of the uterine lining", "A bone condition", "A type of infection"}, 1),

        new QuizQuestion("Which item should be used to clean the external genital area?",
            new String[]{"Harsh chemicals", "Strong perfume", "Clean water and gentle hygiene", "Disinfectant"}, 2),

        new QuizQuestion("What is the purpose of drinking enough water?",
            new String[]{"It supports normal body functions", "It stops menstruation", "It replaces meals", "It prevents every illness"}, 0),

        new QuizQuestion("Which vitamin helps the body absorb iron from plant foods?",
            new String[]{"Vitamin C", "Vitamin D", "Vitamin K", "Vitamin B12"}, 0),

        new QuizQuestion("What is a menstrual cycle?",
            new String[]{"A daily exercise routine", "A recurring process of changes in the reproductive system", "A type of diet", "A sleep pattern"}, 1),

        new QuizQuestion("What should you do before and after changing a menstrual product?",
            new String[]{"Wash your hands", "Use perfume", "Avoid water", "Skip hand hygiene"}, 0),

        new QuizQuestion("Which of these can be a sign that medical advice is needed?",
            new String[]{"Mild, occasional tiredness", "Severe menstrual pain affecting daily activities", "Feeling hungry", "Normal thirst"}, 1),

        new QuizQuestion("Which is a healthy way to manage period discomfort?",
            new String[]{"Ignore severe pain", "Use appropriate comfort measures and seek advice if needed", "Stop drinking water", "Avoid all movement"}, 1),

        new QuizQuestion("Why is it important to change a used sanitary pad regularly?",
            new String[]{"For hygiene and comfort", "To stop the menstrual cycle", "To change body temperature", "To prevent all diseases"}, 0),

        new QuizQuestion("Which practice helps maintain menstrual hygiene?",
            new String[]{"Reuse disposable pads", "Change menstrual products as recommended", "Keep wet products for many hours", "Avoid washing hands"}, 1),

        new QuizQuestion("What is anaemia commonly associated with?",
            new String[]{"Low haemoglobin", "High eyesight", "Strong bones", "Improved hearing"}, 0),

        new QuizQuestion("Which food combination can help iron absorption?",
            new String[]{"Spinach with lemon", "Candy with soda", "Chips with sweets", "Tea with biscuits"}, 0),

        new QuizQuestion("What should be done with a disposable sanitary pad after use?",
            new String[]{"Flush it in the toilet", "Wrap it and place it in a proper waste bin", "Leave it in an open area", "Wash and reuse it"}, 1),

        new QuizQuestion("Is menstruation a normal biological process?",
            new String[]{"Yes", "No", "Only during illness", "Only after marriage"}, 0),

        new QuizQuestion("Which activity can support general health?",
            new String[]{"Regular physical activity", "Avoiding sleep", "Skipping meals", "Never going outdoors"}, 0),

        new QuizQuestion("Why is adequate sleep important?",
            new String[]{"It supports physical and mental well-being", "It replaces water", "It prevents every infection", "It stops periods"}, 0),

        new QuizQuestion("What is a myth about menstruation?",
            new String[]{"It is a normal body process", "Menstruating people are impure", "Cycles can vary", "Hygiene is important"}, 1),

        new QuizQuestion("What should you do if a menstrual product causes irritation?",
            new String[]{"Ignore it always", "Stop using it and seek advice if symptoms continue", "Apply strong perfume", "Use harsh chemicals"}, 1),

        new QuizQuestion("Which of these is important for breast health awareness?",
            new String[]{"Being aware of changes and seeking medical advice", "Ignoring every change", "Using unverified remedies", "Avoiding doctors"}, 0),

        new QuizQuestion("Can menstrual cycle length vary between individuals?",
            new String[]{"Yes", "No, it is identical for everyone", "Only because of exercise", "Only during winter"}, 0),

        new QuizQuestion("Which is a good way to dispose of menstrual waste?",
            new String[]{"Throw it in an open drain", "Use a designated waste bin", "Flush it", "Leave it outdoors"}, 1),

        new QuizQuestion("What is the main purpose of a balanced diet?",
            new String[]{"Provide a range of nutrients", "Replace sleep", "Stop all illnesses", "Avoid all fats"}, 0),

        new QuizQuestion("When should persistent or severe menstrual symptoms be discussed with a healthcare professional?",
            new String[]{"When they affect daily life or cause concern", "Never", "Only after many years", "Only if someone else asks"}, 0),

        new QuizQuestion("Why should personal menstrual products generally not be shared?",
            new String[]{"For personal hygiene", "To save water", "To change cycle length", "To improve nutrition"}, 0),

        new QuizQuestion("What is one benefit of menstrual health education?",
            new String[]{"It helps reduce stigma and misinformation", "It makes periods stop", "It replaces medical care", "It prevents every health condition"}, 0)
    );

    public List<String> getTopics() {
    return List.of(
        "Mixed Topics",
        "Menstrual Health",
        "Personal Hygiene",
        "Nutrition & Anaemia",
        "General Women's Health"
    );
}

public List<String> getDifficulties() {
    return List.of("Beginner", "Intermediate", "Advanced");
}

public List<QuizQuestion> getNewQuiz(
        String topic, String difficulty) {

    List<QuizQuestion> filtered = new ArrayList<>();

    for (int i = 0; i < questionBank.size(); i++) {
        QuizQuestion q = questionBank.get(i);

        boolean topicMatches =
                "Mixed Topics".equals(topic)
                || getTopic(q).equals(topic);

        // Divide the current 30-question bank into
        // three groups of 10 for the difficulty levels.
        boolean difficultyMatches =
                ("Beginner".equals(difficulty) && i < 10)
                || ("Intermediate".equals(difficulty)
                    && i >= 10 && i < 20)
                || ("Advanced".equals(difficulty) && i >= 20);

        if (topicMatches && difficultyMatches) {
            filtered.add(q);
        }
    }

    Collections.shuffle(filtered);

    // If a selected combination has fewer than five
    // questions, use all available questions for that topic.
    if (filtered.size() < 5) {
        filtered = questionBank.stream()
                .filter(q -> "Mixed Topics".equals(topic)
                        || getTopic(q).equals(topic))
                .collect(Collectors.toCollection(ArrayList::new));

        Collections.shuffle(filtered);
    }

    return new ArrayList<>(
            filtered.subList(0, Math.min(5, filtered.size()))
    );
}

private String getTopic(QuizQuestion q) {
    String question = q.getQuestion().toLowerCase();

    if (question.contains("pad")
            || question.contains("menstrual")
            || question.contains("period")
            || question.contains("cycle")) {
        return "Menstrual Health";
    }

    if (question.contains("hygiene")
            || question.contains("hand")
            || question.contains("wash")
            || question.contains("disposable")
            || question.contains("dispose")
            || question.contains("clean")) {
        return "Personal Hygiene";
    }

    if (question.contains("iron")
            || question.contains("anaemia")
            || question.contains("anemia")
            || question.contains("food")
            || question.contains("nutrient")
            || question.contains("diet")
            || question.contains("vitamin")
            || question.contains("water")) {
        return "Nutrition & Anaemia";
    }

    return "General Women's Health";
}

    public int calculateScore(List<QuizQuestion> questions, List<Integer> answers) {
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (answers.get(i) != null &&
                answers.get(i) == questions.get(i).getCorrectAnswer()) {
                score++;
            }
        }

        return score;
    }

    public String getExplanation(QuizQuestion question) {
        return switch (question.getQuestion()) {
            case "How often should a sanitary pad generally be changed?" ->
                "Changing pads regularly helps maintain hygiene and comfort. Follow the product guidance and change sooner when needed.";
            case "Which nutrient helps prevent iron-deficiency anaemia?" ->
                "Iron is needed to make haemoglobin, which carries oxygen in the blood.";
            case "Which is a healthy daily hygiene practice?" ->
                "Regular handwashing helps reduce the spread of germs.";
            case "What should you do about unusual menstrual changes?" ->
                "A healthcare professional can help assess unusual or persistent changes.";
            case "Which food is a source of iron?" ->
                "Spinach contains non-haem iron. Vitamin C foods can help the body absorb it.";
            default ->
                "This answer supports general menstrual health, hygiene or well-being. Seek professional advice for personal health concerns.";
        };
    }
}