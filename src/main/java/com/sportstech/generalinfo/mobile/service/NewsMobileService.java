package com.sportstech.generalinfo.mobile.service;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.model.generalinfo.News;

public interface NewsMobileService {

	Page<News> find(SptRsqlArgs search);

	News findById(Long newsId);

}
