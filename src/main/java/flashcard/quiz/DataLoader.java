
package flashcard.quiz;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final QuestionService service;

    public DataLoader(QuestionService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        if (!service.getAllQuestions().isEmpty()) {
            return;
        }

        addQuestion("What does HTML stand for?",
                "Hyper Text Markup Language",
                "High Text Machine Language",
                "Hyper Tool Multi Language",
                "Home Text Markup Language",
                0,
                "HTML stands for Hyper Text Markup Language.");

        addQuestion("Which programming language is used with Spring Boot?",
                "Python", "Java", "C++", "Ruby",
                1,
                "Spring Boot is primarily used with Java.");

        addQuestion("What does CSS stand for?",
                "Computer Style Sheets",
                "Cascading Style Sheets",
                "Creative Style System",
                "Colorful Style Sheets",
                1,
                "CSS stands for Cascading Style Sheets.");

        addQuestion("Which keyword creates a class in Java?",
                "create", "class", "new", "define",
                1,
                "The class keyword declares a class in Java.");

        addQuestion("What does SQL stand for?",
                "Structured Query Language",
                "Simple Question Language",
                "Standard Quick Language",
                "System Query Logic",
                0,
                "SQL stands for Structured Query Language.");
    }

    private void addQuestion(String question, String op1,
            String op2, String op3, String op4,
            int answer, String explanation) {

        Question q = new Question();
        q.setQuestionText(question);
        q.setOption1(op1);
        q.setOption2(op2);
        q.setOption3(op3);
        q.setOption4(op4);
        q.setCorrectAnswer(answer);
        q.setExplanation(explanation);

        service.saveQuestion(q);
    }
}

