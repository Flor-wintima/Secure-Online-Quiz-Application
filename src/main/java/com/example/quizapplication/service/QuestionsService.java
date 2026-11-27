
package com.example.quizapplication.service;

import com.example.quizapplication.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuestionsService {

    // Store questions in memory
    private final Map<Integer, Question> questions = new HashMap<>();

    // Add sample questions when the application starts
    public QuestionsService() {

        questions.put(1, new Question(
                1,
                "Which programming language are we using for this project?",
                new ArrayList<>(List.of("Python", "Java", "C++", "JavaScript")),
                "Java"
        ));

        questions.put(2, new Question(
                2,
                "Which keyword is used to create a class in Java?",
                new ArrayList<>(List.of("method", "class", "new", "static")),
                "class"
        ));

        questions.put(3, new Question(
                3,
                "Which method is the entry point of a Java application?",
                new ArrayList<>(List.of("start()", "run()", "main()", "execute()")),
                "main()"
        ));
    }

    // Load all quiz questions
    public List<Question> loadQuizzes() {
        return new ArrayList<>(questions.values());
    }

    // Add a new quiz question
    public void addQuiz(Question question) {
        questions.put(question.getId(), question);
    }

    // Edit an existing quiz question
    public void editQuiz(Question question) {
        if (questions.containsKey(question.getId())) {
            questions.put(question.getId(), question);
        }
    }

    // Delete a quiz question using its ID
    public void deleteQuiz(int id) {
        questions.remove(id);
    }
}
