package com.mcqportal.repository;

import com.mcqportal.entity.Answer;
import com.mcqportal.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByResultOrderByQuestionIdAsc(Result result);
}
