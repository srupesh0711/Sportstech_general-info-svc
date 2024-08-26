package com.sportstech.generalinfo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sportstech.config.exception.SportstechException;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.logging.LogUtil;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.dto.FeedbackDTO;
import com.sportstech.generalinfo.repository.FeedbackRepository;
import com.sportstech.generalinfo.service.FeedbackService;
import com.sportstech.generalinfo.service.ZendeskService;
import com.sportstech.model.generalinfo.Feedback;

@Service

public class FeedbackServiceImpl implements FeedbackService {

	@Autowired
	private ZendeskService zendeskCreateTicket;

	@Autowired
	private FeedbackRepository feedbackRepository;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private LogUtil log;

	@Override
	public String createFeedback(FeedbackDTO request) {
		String result = "";
		try {
			result = zendeskCreateTicket.send(request);
		} catch (Exception e) {
			log.error("GENERAL-INFO-SVC :: GeneralInfoServiceImpl :: Error in calling creating ticket : ", e);
			throw e;
		}
		return result;
	}

	@Override
	public Page<Feedback> find(SptRsqlArgs args) {
		return feedbackRepository.findAll(args);
	}

	@Override
	public Feedback findById(Long id) {
		Feedback feedback = feedbackRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});

		return feedback;
	}

}
