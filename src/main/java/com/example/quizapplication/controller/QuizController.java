
package com.example.quizapplication.controller;

import com.example.quizapplication.service.QuizUserDetailsService;
import com.example.quizapplication.service.QuestionsService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Controller
public class QuizController {

    private final QuizUserDetailsService userDetailsService;
    private final QuestionsService questionsService;

    public QuizController(QuizUserDetailsService userDetailsService,
                          QuestionsService questionsService) {
        this.userDetailsService = userDetailsService;
        this.questionsService = questionsService;
    }


    // Display the login page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Display the registration page
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // Process user registration
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email) {

        userDetailsService.registerUser(
                username, password, email, "ROLE_USER");

        return "redirect:/login";
    }


    // Display the add quiz page
    @GetMapping("/addQuiz")
    public String addQuizPage() {
        return "addQuiz";
    }

    // Add a new quiz question
    @PostMapping("/addQuiz")
    public String addQuiz(@ModelAttribute com.example.quizapplication.model.Question question) {
        questionsService.addQuiz(question);
        return "redirect:/";
    }

    // Display the edit quiz page
    @GetMapping("/editQuiz/{id}")
    public String editQuizPage(@PathVariable int id, Model model) {

        var question = questionsService.loadQuizzes()
                .stream()
                .filter(q -> q.getId() == id)
                .findFirst()
                .orElse(null);

        if (question == null) {
            return "redirect:/quizList";
        }

        model.addAttribute("question", question);

        return "editQuiz";
    }

    // Update an existing quiz question
    @PostMapping("/editQuiz")
    public String editQuiz(@ModelAttribute com.example.quizapplication.model.Question question) {

        questionsService.editQuiz(question);

        return "redirect:/quizList";
    }

    // Delete a quiz question
    @PostMapping("/deleteQuiz/{id}")
    public String deleteQuiz(@PathVariable int id) {

        questionsService.deleteQuiz(id);

        return "redirect:/quizList";
    }


    // Display quiz questions on the home page
    // Redirect the home page to the quiz page
    @GetMapping("/")
    public String home() {
        return "redirect:/quiz";
    }

    // Process submitted answers
    @PostMapping("/submitAnswers")
    public String submitAnswers(@RequestParam Map<String, String> answers,
                                Model model) {

        int score = 0;
        System.out.println("SUBMIT ANSWERS METHOD IS RUNNING!");

        // Get all quiz questions
        var questions = questionsService.loadQuizzes();

        // Check each submitted answer
        for (var question : questions) {

            String selectedAnswer = answers.get("question_" + question.getId());

            if (java.util.Objects.equals(
                    selectedAnswer, question.getCorrectAnswer())) {
                score++;
            }
        }

        // Calculate total questions and percentage
        int totalQuestions = questions.size();

        double percentage = totalQuestions == 0
                ? 0.0
                : (double) score / totalQuestions * 100;
        String formattedPercentage = String.format("%.2f", percentage);


        // Send results to the result page
        model.addAttribute("score", score);
        model.addAttribute("totalQuestions", totalQuestions);

        model.addAttribute("percentage", formattedPercentage);
        System.out.println("Score: " + score);
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("Percentage: " + percentage);

        return "result";
    }
    // Display the result page
    @GetMapping("/result")
    public String result() {
        return "result";
    }

    // Display the quiz page
    @GetMapping("/quiz")
    public String showQuiz(Model model) {
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "quiz";
    }

    // Display the quiz list for administrators
    @GetMapping("/quizList")
    public String showQuizList(Model model) {
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "quizList";
    }






}
