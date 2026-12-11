package com.womenshealth.controller;

import com.womenshealth.model.QuizQuestion;
import com.womenshealth.service.QuizService;
import com.womenshealth.service.QuizAttemptService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class QuizController {

    private final QuizService quizService;
    private final QuizAttemptService attemptService;

    public QuizController(
            QuizService quizService,
            QuizAttemptService attemptService) {
        this.quizService = quizService;
        this.attemptService = attemptService;
    }

    private String studentEmail(HttpSession session) {
        if (!"STUDENT".equals(session.getAttribute("userRole"))) {
            return null;
        }
        Object user = session.getAttribute("loggedInUser");
        return user == null ? null : user.toString();
    }

    @GetMapping("/quiz")
    public String showQuizSetup(HttpSession session, Model model) {
        if (studentEmail(session) == null) {
            return "redirect:/login";
        }

        model.addAttribute("topics", quizService.getTopics());
        model.addAttribute("difficulties",
                quizService.getDifficulties());

        return "quiz-setup";
    }

    @PostMapping("/quiz/start")
    public String startQuiz(
            @RequestParam String topic,
            @RequestParam String difficulty,
            HttpSession session,
            Model model) {

        if (studentEmail(session) == null) {
            return "redirect:/login";
        }

        if (!quizService.getTopics().contains(topic)
                || !quizService.getDifficulties().contains(difficulty)) {
            return "redirect:/quiz";
        }

        List<QuizQuestion> questions =
                quizService.getNewQuiz(topic, difficulty);

        if (questions.size() < 5) {
            return "redirect:/quiz";
        }

        session.setAttribute("activeQuizQuestions", questions);
        session.setAttribute("quizTopic", topic);
        session.setAttribute("quizDifficulty", difficulty);

        model.addAttribute("questions", questions);
        model.addAttribute("topic", topic);
        model.addAttribute("difficulty", difficulty);

        return "quiz";
    }

    @PostMapping("/quiz/submit")
    public String submitQuiz(
            @RequestParam Map<String, String> formData,
            HttpSession session,
            Model model) {

        String email = studentEmail(session);
        if (email == null) {
            return "redirect:/login";
        }

        @SuppressWarnings("unchecked")
        List<QuizQuestion> questions =
                (List<QuizQuestion>) session.getAttribute(
                        "activeQuizQuestions");

        if (questions == null || questions.size() != 5) {
            return "redirect:/quiz";
        }

        List<Integer> answers = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            String answer = formData.get("answers[" + i + "]");

            if (answer == null || answer.isBlank()) {
                model.addAttribute("errorMessage",
                        "Please answer all five questions.");
                model.addAttribute("questions", questions);
                model.addAttribute("topic",
                        session.getAttribute("quizTopic"));
                model.addAttribute("difficulty",
                        session.getAttribute("quizDifficulty"));
                return "quiz";
            }

            try {
                int selected = Integer.parseInt(answer);

                if (selected < 0 ||
                        selected >= questions.get(i).getOptions().length) {
                    throw new NumberFormatException();
                }

                answers.add(selected);

            } catch (NumberFormatException e) {
                model.addAttribute("errorMessage",
                        "Invalid answer. Please try again.");
                model.addAttribute("questions", questions);
                model.addAttribute("topic",
                        session.getAttribute("quizTopic"));
                model.addAttribute("difficulty",
                        session.getAttribute("quizDifficulty"));
                return "quiz";
            }
        }

        int score = quizService.calculateScore(questions, answers);

        String topic = (String) session.getAttribute("quizTopic");
        String difficulty =
                (String) session.getAttribute("quizDifficulty");

        List<Map<String, Object>> review = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            QuizQuestion q = questions.get(i);
            int selected = answers.get(i);
            int correct = q.getCorrectAnswer();

            Map<String, Object> item = new LinkedHashMap<>();
            item.put("question", q.getQuestion());
            item.put("options", q.getOptions());
            item.put("selectedAnswer", q.getOptions()[selected]);
            item.put("correctAnswer", q.getOptions()[correct]);
            item.put("isCorrect", selected == correct);
            item.put("explanation", quizService.getExplanation(q));

            review.add(item);
        }

        session.setAttribute("lastQuizReview", review);

        attemptService.saveAttempt(
                email, topic, difficulty, score, questions.size());

        List<Map<String, Object>> attempts =
                attemptService.getAttempts(email);

        int attemptId = ((Number) attempts.get(0).get("id")).intValue();

        double percentage = score * 100.0 / questions.size();

        model.addAttribute("score", score);
        model.addAttribute("total", questions.size());
        model.addAttribute("percentage", percentage);
        model.addAttribute("topic", topic);
        model.addAttribute("difficulty", difficulty);
        model.addAttribute("certificateEligible", percentage >= 80);
        model.addAttribute("attemptId", attemptId);

        session.removeAttribute("activeQuizQuestions");
        session.removeAttribute("quizTopic");
        session.removeAttribute("quizDifficulty");

        return "quiz-result";
    }

    @GetMapping("/quiz/review")
    public String reviewQuiz(HttpSession session, Model model) {
        if (studentEmail(session) == null) {
            return "redirect:/login";
        }

        Object savedReview = session.getAttribute("lastQuizReview");

        if (savedReview == null) {
            return "redirect:/quiz";
        }

        model.addAttribute("review", savedReview);
        return "quiz-review";
    }

    @GetMapping("/quiz/history")
    public String quizHistory(HttpSession session, Model model) {
        String email = studentEmail(session);

        if (email == null) {
            return "redirect:/login";
        }

        model.addAttribute("attempts",
                attemptService.getAttempts(email));
        model.addAttribute("bestScores",
                attemptService.getBestScores(email));

        return "quiz-history";
    }

    @GetMapping("/quiz/certificate/{id}")
    public String certificate(
            @PathVariable int id,
            HttpSession session,
            Model model) {

        String email = studentEmail(session);

        if (email == null) {
            return "redirect:/login";
        }

        Map<String, Object> attempt =
                attemptService.getAttempt(email, id);

        if (attempt == null ||
                ((Number) attempt.get("percentage")).doubleValue() < 80) {
            return "redirect:/quiz/history";
        }

        model.addAttribute("attempt", attempt);
        return "quiz-certificate";
    }
}