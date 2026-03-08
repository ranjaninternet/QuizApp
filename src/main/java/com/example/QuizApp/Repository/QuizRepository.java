package com.example.QuizApp.Repository;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByDifficulty(String difficulty);
    @Query("SELECT q FROM Quiz q LEFT JOIN FETCH q.questions qu LEFT JOIN FETCH qu.options WHERE q.id = :id")
    Optional<Quiz> findByIdWithQuestionsAndOptions(@Param("id") Long id);
    
}
