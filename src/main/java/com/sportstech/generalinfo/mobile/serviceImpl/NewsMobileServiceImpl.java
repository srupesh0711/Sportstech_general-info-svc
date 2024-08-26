package com.sportstech.generalinfo.mobile.serviceImpl;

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
import com.sportstech.generalinfo.mobile.service.NewsMobileService;
import com.sportstech.generalinfo.repository.NewsRepository;
import com.sportstech.model.generalinfo.News;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NewsMobileServiceImpl implements NewsMobileService {

	@Autowired
	private NewsRepository NewsRepository;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private LogUtil log;

	@Override
	public Page<News> find(SptRsqlArgs args) {
		return NewsRepository.findAll(args);
	}

	@Override
	public News findById(Long id) {
		News news = NewsRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});

		return news;
	}

}
