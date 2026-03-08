package com.example.QuizApp.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizResultDTO {

    private int totalScore;
    private int maxScore;
    private double percentage;
    private List<QuestionFeedbackDTO> feedback;
    
}
