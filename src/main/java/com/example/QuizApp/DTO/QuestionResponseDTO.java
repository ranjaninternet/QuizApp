package com.example.LMS.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionResponseDTO {
    
    private Long id;
    private String text;
    private int points;
    private List<OptionResposeDTO> options;
}
