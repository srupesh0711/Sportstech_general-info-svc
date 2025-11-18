package com.sportstech.generalinfo.mobile.service;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.model.generalinfo.Faq;
import org.springframework.data.domain.Page;

public interface SgymFaqMobileService {

	Page<Faq> find(SptRsqlArgs search);

	Faq findById(Long faqId);

}
