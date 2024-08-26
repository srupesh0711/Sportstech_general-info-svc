package com.sportstech.generalinfo.service.impl;

import java.util.Map;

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
import com.sportstech.config.util.RestUtil;
import com.sportstech.generalinfo.dto.NewsDTO;
import com.sportstech.generalinfo.repository.NewsRepository;
import com.sportstech.generalinfo.service.NewsService;
import com.sportstech.model.generalinfo.News;

@Service

public class NewsServiceImpl implements NewsService {

	@Autowired
	private NewsRepository newsRepository;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private LogUtil log;

	@Override
	public News createNews(News request) {
		try {
			return newsRepository.save(request);
		} catch (Exception e) {
			log.error("GENERAL-INFO-SVC :: GeneralInfoServiceImpl :: Error in calling creating ticket : ", e);
			throw e;
		}
	}

	@Override
	public Page<News> find(SptRsqlArgs args) {
		return newsRepository.findAll(args);
	}

	@Override
	public News findById(Long id) {
		News news = newsRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});

		return news;
	}

	@Override
	public News updateNews(Long id, Map<String, Object> requestBody) {
		News news = newsRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});
		RestUtil.applyPatch(news, requestBody, News.class);
		return newsRepository.save(news);
	}

	@Override
	public void removeNews(Long newsId) {
		newsRepository.deleteById(newsId);
	}

	@Override
	public void updateNewsPublishStatus(NewsDTO requestBody) {
		requestBody.getIds().stream().forEach(id -> {
			News news = newsRepository.findById(id).orElseThrow(() -> {
				throw new SportstechException(HttpStatus.NOT_FOUND,
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
								.getBody());
			});
			news.setPublish(requestBody.getPublish());
			newsRepository.save(news);
		});
	}

}
