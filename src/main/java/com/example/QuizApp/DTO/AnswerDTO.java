package com.example.QuizApp.DTO;

import org.antlr.v4.runtime.misc.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerDTO {
    @NotNull(message = "Question ID is required")
    private Long questionId;
    @NotNull(message = "Selected Option ID is required")
    private Long selectedOptionId;
}
