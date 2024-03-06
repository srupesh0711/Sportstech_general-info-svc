package com.sportstech.generalinfo.mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsql;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.response.MobileResponseData;
import com.sportstech.config.response.Response;
import com.sportstech.generalinfo.mobile.service.NewsMobileService;
import com.sportstech.model.generalinfo.News;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class NewsMobileController {

	@Autowired
	private NewsMobileService newsMobileService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@GetMapping(value = { "/mobile/news/", "/mobile/news" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<Page<News>>> allNews(@SptRsql(News.class) SptRsqlArgs args) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, newsMobileService.find(args), null);
	}

	@GetMapping(value = { "/mobile/news/{newsId}/", "/mobile/news/{newsId}" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<News>> getOneNews(@PathVariable("newsId") Long newsId) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, newsMobileService.findById(newsId), null);
	}

}
