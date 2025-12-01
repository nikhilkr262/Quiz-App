package com.nikhil.questionservice.dao;
import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nikhil.questionservice.model.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer> {
	
	List<Question> findByCategory(String category);
	
	
	//@Query(value = "SELECT * FROM question g where g.category=?1 ORDER BY RAND() LIMIT:2",nativeQuery = true)
	//List<Question> findRandomQuestionByCategory(String category, int numQ);
	
	@Query(value = "SELECT g.id FROM question g WHERE g.category = :category ORDER BY RAND()",
		       nativeQuery = true)
		List<Integer> findRandomQuestionByCategory(@Param("category") String category,
		                                            Pageable pageable);

	

}
