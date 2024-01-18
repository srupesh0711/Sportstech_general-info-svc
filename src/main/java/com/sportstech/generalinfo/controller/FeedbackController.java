package com.sportstech.generalinfo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsql;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.response.Response;
import com.sportstech.config.response.StandardResponseData;
import com.sportstech.generalinfo.dto.FeedbackDTO;
import com.sportstech.generalinfo.service.FeedbackService;
import com.sportstech.model.generalinfo.Feedback;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/feedback")
@Slf4j
public class FeedbackController {

	@Autowired
	private FeedbackService feedbackService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@PostMapping(value = { "/", "" })
	public ResponseEntity<StandardResponseData<String>> addFeedback(@RequestBody FeedbackDTO request) throws Exception {
		return Response
				.standard(
						systemMessageHandler.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_CREATED_SUCCESSFULLY,
								SystemMessageScopeConstants.FEEDBACK).getBody(),
						HttpStatus.OK, feedbackService.createFeedback(request));
	}

	@GetMapping(value = { "/", "" })
	@JsonView(Views.Cms.class)
	public ResponseEntity<StandardResponseData<Page<Feedback>>> allFeedbacks(@SptRsql(Feedback.class) SptRsqlArgs args) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, feedbackService.find(args));
	}

	@GetMapping(value = { "/{feedbackId}/", "/{feedbackId}" })
	@JsonView(Views.Cms.class)
	public ResponseEntity<StandardResponseData<Feedback>> getOneFeedback(@PathVariable("feedbackId") Long feedbackId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.FEEDBACK).getBody(),
						HttpStatus.OK, feedbackService.findById(feedbackId));
	}

}
