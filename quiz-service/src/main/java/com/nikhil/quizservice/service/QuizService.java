package com.nikhil.quizservice.service;

import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.bouncycastle.util.Integers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

//import com.nikhil.quizservice.dao.QuestionDao;
import com.nikhil.quizservice.dao.QuizDao;
import com.nikhil.quizservice.feign.QuizInterface;
//import com.nikhil.quizservice.model.Question;
import com.nikhil.quizservice.model.QuestionWrapper;
import com.nikhil.quizservice.model.Quiz;
import com.nikhil.quizservice.model.Response;

@Service
public class QuizService {
	
	@Autowired
	QuizDao quizDao;
	
	@Autowired
	QuizInterface quizInterface;
	
	//@Autowired
	//QuestionDao questionDao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

		//call to generate url - RestTemplate http:localhost:8080/question/generate
		List<Integer> questions= quizInterface.getQuestionsForQuiz(category, numQ).getBody();
		Quiz quiz=new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionIds(questions);
		quizDao.save(quiz);
		
		
		return new ResponseEntity<>("Success",HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		
		Quiz quiz= quizDao.findById(id).get();
		List<Integer> questionIds=quiz.getQuestionIds();
		ResponseEntity<List<QuestionWrapper>> questions= quizInterface.getQuestionFromId(questionIds);
		return questions; 
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		
		ResponseEntity<Integer> score= quizInterface.getScore(responses);
		return score;
	}
	
	

}
