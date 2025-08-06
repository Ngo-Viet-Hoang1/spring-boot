package com.twiliver.quizzapp.quizz;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.twiliver.quizzapp.question.Question;
import com.twiliver.quizzapp.question.QuestionRepo;

@Service
public class QuizzService {

    private final QuizzRepo quizzRepo;
    private final QuestionRepo questionRepo;

    public QuizzService(QuizzRepo quizzRepo, QuestionRepo questionRepo) {
        this.quizzRepo = quizzRepo;
        this.questionRepo = questionRepo;
    }

    public ResponseEntity<Quizz> createQuizz(String title, int numQ, String category) {
        try {
            List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ);

            Quizz quizz = new Quizz();
            quizz.setTitle(title);
            quizz.setQuestions(questions);
            quizzRepo.save(quizz);

            return ResponseEntity.ok(quizz);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new Quizz());
        }
    }

    public ResponseEntity<Quizz> getQuizzById(Integer id) {
        try {
            return quizzRepo.findById(id)
                    .map(quizz -> ResponseEntity.ok(quizz))
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new Quizz());
        }
    }

    public ResponseEntity<List<Question>> getQuestionsByQuizzId(Integer id) {
        try {
            var quizz = quizzRepo.findById(id);
            var questions = quizz.map(Quizz::getQuestions).orElse(List.of());

            return ResponseEntity.ok(questions);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(List.of());
        }
    }

}
