package com.example.QuizApp.controller;

import org.apache.catalina.connector.Response;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

public class QuizController {

    private static final String ROLE_ADMIN = "ROLE_ADMIN";

    private final QuizService quizService;

    @GetMapping
    public ResponseEntity<List<QuizSummaryDTO>> getAllQuizzes() {
        List<QuizSummaryDTO> quizzes = quizService.getAllQuizzes();
        return ResponseEntity.ok(quizzes);
    }
    @GetMapping("/{id}")
    public ResponseEntity<QuizResponseDTO> getQuizById(@PathVariable Long id, Authentication authentication) {
        boolean inlcudeCorrectAnswers = hasAdminRole(authentication);
        QuizResponseDTO quiz = quizService.getQuizById(id, inlcudeCorrectAnswers);
        return ResponseEntity.ok(quiz);
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<QuizResponseDTO> createQuiz(@Valid @RequestBody QuizRequestDTO quizRequest) {
    QuizResponseDTO createdQuiz = quizService.createQuiz(quizRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdQuiz);
}

@PutMapping("/{id}")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public ResponseEntity<QuizResponseDTO> updateQuiz(@PathVariable Long id, @Valid @RequestBody QuizRequestDTO quizRequest) {
    QuizResponseDTO updatedQuiz = quizService.updateQuiz(id, quizRequest);
    return ResponseEntity.ok(updatedQuiz);
}

@DeleteMapping("/{id}")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public ResponseEntity<Void> deleteQuiz(@PathVariable Long id) {
    quizService.deleteQuiz(id);
    return ResponseEntity.noContent().build();
}

@PostMapping("/{id}/submit")
public ResponseEntity<QuizResultDTO> submitQuiz(@PathVariable Long id, @Valid @RequestBody QuizSubmissionDTO submission) {
    QuizResultDTO result = quizService.submitQuiz(id, submission);
    return ResponseEntity.ok(result);
}

private static boolean hasAdminRole(Authentication authentication){
    if (authentication == null || authentication.getAuthorities() == null) {
        return false;
    }
    return authentication.getAuthorities().contains(new SimpleGrantedAuthority(ROLE_ADMIN));
}
}