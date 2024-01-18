package com.sportstech.generalinfo.mobile.service;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.model.generalinfo.Faq;

public interface FaqMobileService {

	Page<Faq> find(SptRsqlArgs search);

	Faq findById(Long faqId);

}
