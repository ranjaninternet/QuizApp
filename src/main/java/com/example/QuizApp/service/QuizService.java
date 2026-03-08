package com.example.QuizApp.service;

import org.springframework.stereotype.Service;

import com.example.QuizApp.DTO.QuizResponseDTO;
import com.example.QuizApp.entity.Quiz;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {
    
    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;

    @Transactional(readOnly = true)
    public QuizResponseDTO getQuizById(Long id, boolean includeQuestions) {
        Quiz quiz = quizRepository.findByIdWithQuestionsAndOptions(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found with id: " + id));
        return quizMapper.toQuizResponseDTO(quiz, includeCorrectAnswers);
    }

    @Transactional(readOnly = true)
    public List<QuizSummaryDTO> getAllQuizzes(){
        return quizRepository.findAll().stream()
                .map(quizMapper::toQuizSummaryDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public QuizResponseDTO createQuiz(QuizRequestDTO request){
        Quiz quiz = Quiz.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .difficulty(request.getDifficulty())
                .build();
        if (request.getQuestions() != null) {
            quiz.setQuestions(request.getQuestions().stream()
                    .map(q -> quizMapper.toQuestionEntity(q, quiz))
                    .collect(Collectors.toList()));
        }
        Quiz savedQuiz = quizRepository.save(quiz);
        return quizMapper.toQuizResponseDTO(savedQuiz, true);
    }

    @Transactional
    public QuizResponseDTO updateQuiz(Long id, QuizRequestDTO request){
        Quiz quiz = quizRepository.findByIdWithQuestionsAndOptions(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found with id: " + id));
        quiz.setTitle(request.getTitle());
        quiz.setDescription(request.getDescription());
        quiz.setDifficulty(request.getDifficulty());
        quiz.getQuestions().clear();
        if (request.getQuestions() != null) {
            quiz.getQuestions().addAll(request.getQuestions().stream()
                    .map(q -> quizMapper.toQuestionEntity(q, quiz))
                    .collect(Collectors.toList()));
        }
        // Handle questions and options update logic here (add/remove/update)
        Quiz updatedQuiz = quizRepository.save(quiz);
        return quizMapper.toQuizResponseDTO(updatedQuiz, true);

        @Transactional
        public void deleteQuiz(Long id){
            if (!quizRepository.existsById(id)) {
                throw new ResourceNotFoundException("Quiz not found with id: " + id);
            }
            quizRepository.deleteById(id);
        }

    @Transactional(readOnly = true)
    public QuizResultDTO calculateQuizResult(Long quizId, QuizSubmissionDTO submission){
        Quiz quiz = quizRepository.findByIdWithQuestionsAndOptions(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found with id: " + quizId));
        int totalQuestions = quiz.getQuestions().size();
        int correctAnswers = 0;
        for (Question question : quiz.getQuestions()) {
            Long selectedOptionId = submission.getAnswers().get(question.getId());
            if (selectedOptionId != null) {
                Option selectedOption = question.getOptions().stream()
                        .filter(o -> o.getId().equals(selectedOptionId))
                        .findFirst()
                        .orElse(null);
                if (selectedOption != null && selectedOption.isCorrect()) {
                    correctAnswers++;
                }
            }
        }
        double score = (double) correctAnswers / totalQuestions * 100;
        return QuizResultDTO.builder()
                .totalQuestions(totalQuestions)
                .correctAnswers(correctAnswers)
                .score(score)
                .build();   
    }            
    }
