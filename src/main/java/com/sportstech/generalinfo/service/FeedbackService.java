package com.sportstech.generalinfo.service;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.dto.FeedbackDTO;
import com.sportstech.model.generalinfo.Feedback;

public interface FeedbackService {

	String createFeedback(FeedbackDTO request) throws Exception;

	Page<Feedback> find(SptRsqlArgs search);

	Feedback findById(Long feedbackId);

}
