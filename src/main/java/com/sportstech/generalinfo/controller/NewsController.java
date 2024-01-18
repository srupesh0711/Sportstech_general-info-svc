package com.sportstech.generalinfo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
import com.sportstech.generalinfo.dto.NewsDTO;
import com.sportstech.generalinfo.service.NewsService;
import com.sportstech.model.generalinfo.News;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class NewsController {

	@Autowired
	private NewsService newsService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@PostMapping(value = { "/news/", "/news" })
	public ResponseEntity<StandardResponseData<String>> addNews(@RequestBody News request) throws Exception {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, newsService.createNews(request));
	}

	@GetMapping(value = { "/news/", "/news" })
	@JsonView(Views.CmsDetailed.class)
	public ResponseEntity<StandardResponseData<Page<News>>> allNews(@SptRsql(News.class) SptRsqlArgs args) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, newsService.find(args));
	}

	@GetMapping(value = { "/news/{newsId}/", "/news/{newsId}" })
	public ResponseEntity<StandardResponseData<News>> getOneNews(@PathVariable("newsId") Long newsId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, newsService.findById(newsId));
	}

	@PatchMapping(value = { "/news/{newsId}/", "/news/{newsId}" })
	@JsonView(Views.Patch.class)
	public ResponseEntity<StandardResponseData<News>> updateNews(@PathVariable("newsId") Long newsId,
			@RequestBody Map<String, Object> requestBody) {
		News news = newsService.updateNews(newsId, requestBody);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, news);
	}

	@DeleteMapping(value = { "/news/{newsId}/", "/news/{newsId}" })
	@JsonView(Views.CmsDetailed.class)
	public ResponseEntity<StandardResponseData<News>> removeNews(@PathVariable("newsId") Long newsId) {
		newsService.removeNews(newsId);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, null);
	}

	@PatchMapping(value = { "/news/publish", "/news/publish/" })
	public ResponseEntity<StandardResponseData<String>> updateNewsPublishStatus(@RequestBody NewsDTO request) {
		newsService.updateNewsPublishStatus(request);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, null);
	}

}
