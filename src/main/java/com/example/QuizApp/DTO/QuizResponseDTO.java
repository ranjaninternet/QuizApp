package com.example.QuizApp.DTO;

import com.example.QuizApp.entity.Quiz;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizResponseDTO {
    
    private Long id;
    private String title;
    private String description;
    private Quiz.Difficulty difficulty;
    private Instant createdAt;
    private Instant updatedAt;
    private List<QuestionResponseDTO> questions;
}
