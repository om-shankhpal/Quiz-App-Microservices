package com.microservice.question_service.repository;

import com.microservice.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
     List<Question> findByCategory(String category);

    @Query(value = "SELECT q.id FROM question q WHERE q.category = :categoryName ORDER BY RANDOM() LIMIT :numQuestions", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(String categoryName, Integer numQuestions);
}
