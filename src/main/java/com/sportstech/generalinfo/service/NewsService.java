package com.sportstech.generalinfo.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.dto.NewsDTO;
import com.sportstech.model.generalinfo.News;

public interface NewsService {

	News createNews(News request) throws Exception;

	Page<News> find(SptRsqlArgs search);

	News findById(Long newsId);

	News updateNews(Long newsId, Map<String, Object> requestBody);

	void removeNews(Long newsId);

	void updateNewsPublishStatus(NewsDTO request);

}
