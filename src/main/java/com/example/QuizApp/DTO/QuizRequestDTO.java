package com.example.QuizApp.DTO;

import com.example.QuizApp.entity.Quiz;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizRequestDTO {
    
    @NotBlank(message = "Quiz title is required")
    private String title;
    @NotBlank(message = "Quiz description is required")
    private String description;
    @NotBlank(message = "Quiz difficulty is required")
    private Quiz.Difficulty difficulty;

    @NotEmpty(message = "At least one question is required")
    @Valid
    private List<QuestionRequestDTO> questions;
}
