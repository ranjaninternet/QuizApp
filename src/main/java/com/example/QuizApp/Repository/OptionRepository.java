package com.example.QuizApp.Repository;

import java.util.List;

public class OptionRepository extends JpaRepository<Option, Long> {
    
    List<Option> findByQuestionId(Long questionId);
}
