package com.sportstech.generalinfo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.sportstech.generalinfo.dto.FeedbackDTO;
import com.sportstech.model.generalinfo.Feedback;

public interface FeedbackService {

	String createFeedback(FeedbackDTO request) throws Exception;

	Page<Feedback> find(Pageable pageInfo);

	Feedback findById(Long feedbackId);

}
