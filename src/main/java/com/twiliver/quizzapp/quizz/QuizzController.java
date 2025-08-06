package com.twiliver.quizzapp.quizz;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.twiliver.quizzapp.question.Question;

@RestController
@RequestMapping("quizz")
public class QuizzController {

    private final QuizzService quizzService;

    public QuizzController(QuizzService quizzService) {
        this.quizzService = quizzService;
    }

    @PostMapping("create")
    public ResponseEntity<Quizz> createQuizz(@RequestParam String title, @RequestParam int numQ, @RequestParam String category) {
        return quizzService.createQuizz(title, numQ, category);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quizz> getQuizz(@PathVariable Integer id) {
        return quizzService.getQuizzById(id);
    }

    @GetMapping("/{id}/questions")
    public ResponseEntity<List<Question>> getQuestionsByQuizzId(@PathVariable Integer id) {
        return quizzService.getQuestionsByQuizzId(id);
    }

}
