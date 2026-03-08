package com.example.QuizApp.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionRequestDTO {
    @NotBlank(message = "Question text is required")
    private String text;

    @Positive(message = "Points must be a positive integer")
    private int points;

    @NotBlank(message = "option list is required")
    @Size(min = 2, message = "At least two options are required")
    @Valid
    private List<OptionRequestDTO> options;
}
