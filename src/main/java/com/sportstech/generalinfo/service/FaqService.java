package com.sportstech.generalinfo.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.dto.FaqDTO;
import com.sportstech.model.generalinfo.Faq;

public interface FaqService {

	Faq createFaq(Faq request) throws Exception;

	Page<Faq> find(SptRsqlArgs search);

	Faq findById(Long faqId);

	Faq updateFaq(Long faqId, Map<String, Object> requestBody);

	void removeFaq(Long faqId);

	void updateFaqPublishStatus(FaqDTO request);

}
