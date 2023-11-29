package com.sportstech.generalinfo.repository;

import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.model.generalinfo.Feedback;

@RepositoryRestResource(exported = false)
public interface FeedbackRepository extends SportstechRepository<Feedback, Long> {

}
