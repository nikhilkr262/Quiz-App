package com.nikhil.quizservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.quizservice.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer>{

}
