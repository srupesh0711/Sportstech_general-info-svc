package com.sportstech.generalinfo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.generalinfo.feedback.dto.FeedbackUserDTO;
import com.sportstech.model.generalinfo.Feedback;

@RepositoryRestResource(exported = false)
public interface FeedbackRepository extends SportstechRepository<Feedback, Long> {

	@Query(value = "SELECT * FROM feedback WHERE LOWER(email) = LOWER(:email) ORDER BY created_date DESC LIMIT 1", nativeQuery = true)
	Optional<Feedback> checkExistFeedback(String email);

	@Query(value = "SELECT name FROM users WHERE LOWER(email) = LOWER(:email)", nativeQuery = true)
	Optional<FeedbackUserDTO> checkUserName(String email);

}
