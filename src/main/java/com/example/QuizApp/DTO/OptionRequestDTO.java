package com.example.QuizApp.DTO;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OptionRequestDTO {
    @NotBlank(message = "Option text is required")
    private String text;
    @NotBlank(message = "isCorrect field is required")
    private boolean isCorrect;
}
