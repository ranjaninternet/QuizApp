package com.example.QuizApp.DTO;

import org.springframework.validation.annotation.Validated;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizSubmissionDTO {
    
    @Valid
    @NotBlank(message = "answer list is required")
    private List<AnswerDTO> answers;
}
