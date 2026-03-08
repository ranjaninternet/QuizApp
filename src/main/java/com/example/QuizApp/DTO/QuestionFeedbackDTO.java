package com.example.QuizApp.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionFeedbackDTO {
    
    private Long questionId;
    private String questionText;
    private boolean wasCorrect;
    private String correctAnswerText;
    private int pointsAwarded;  
    private int questionPoints;
}
