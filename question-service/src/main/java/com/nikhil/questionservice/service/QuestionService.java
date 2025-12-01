package com.nikhil.questionservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.nikhil.questionservice.QuestionServiceApplication;
import com.nikhil.questionservice.dao.QuestionDao;
import com.nikhil.questionservice.model.Question;
import com.nikhil.questionservice.model.QuestionWrapper;
import com.nikhil.questionservice.model.Response;

@Service
public class QuestionService {

    private final QuestionServiceApplication questionServiceApplication;
	
	@Autowired
	QuestionDao questionDao;

    QuestionService(QuestionServiceApplication questionServiceApplication) {
        this.questionServiceApplication = questionServiceApplication;
    }

	public ResponseEntity<List<Question>> getAllQuestion() {
		// TODO Auto-generated method stub
		try {
			return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
		}
		catch(Exception e){
			e.printStackTrace();	
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}

	
	public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
		// TODO Auto-generated method stub
		try {
			return new ResponseEntity<> (questionDao.findByCategory(category),HttpStatus.OK);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<> (questionDao.findByCategory(category),HttpStatus.OK);
	}

	
	
	public ResponseEntity<String> addQuestion(Question question) {
		// TODO Auto-generated method stub
		try {
			questionDao.save(question);
			return new ResponseEntity<> ("Success",HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<> ("Failed",HttpStatus.BAD_REQUEST);
	}


	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
		// TODO Auto-generated method stub
		Pageable p = (Pageable) PageRequest.of(0, numQuestions);
		List<Integer> questions= questionDao.findRandomQuestionByCategory(categoryName,p);
		return new ResponseEntity<>(questions,HttpStatus.OK);
	}


	public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {
		List<QuestionWrapper> wrappers =  new ArrayList<>();
		
		List<Question> questions=new ArrayList<Question>();
		for(Integer id: questionIds)
		{
			questions.add(questionDao.findById(id).get());
			
		}
		for(Question q: questions)
		{
			QuestionWrapper qw= new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
			wrappers.add(qw);
			//if it will not work then add do it like part-2:: 10:45
		}
		return new ResponseEntity<>(wrappers,HttpStatus.OK);
	}

	public ResponseEntity<Integer> getScore(List<Response> responses) {
		int right=0;
		for(Response response: responses)
		{
			Optional<Question> question= questionDao.findById(response.getId());
			if(response.getResponse().equals(question.get().getRightAnswer()))
				right++;	
		}
		return new ResponseEntity<>(right,HttpStatus.OK);
	}
	
	

}
