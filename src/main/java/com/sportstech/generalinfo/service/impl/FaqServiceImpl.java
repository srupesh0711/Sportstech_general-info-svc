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
import com.sportstech.generalinfo.dto.FaqDTO;
import com.sportstech.generalinfo.repository.FaqRepository;
import com.sportstech.generalinfo.service.FaqService;
import com.sportstech.model.generalinfo.Faq;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class FaqServiceImpl implements FaqService {

	@Autowired
	private FaqRepository faqRepository;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private LogUtil log;

	@Override
	public Faq createFaq(Faq request) {
		try {
			return faqRepository.save(request);
		} catch (Exception e) {
			log.error("GENERAL-INFO-SVC :: GeneralInfoServiceImpl :: Error in calling creating ticket : ", e);
			throw e;
		}
	}

	@Override
	public Page<Faq> find(SptRsqlArgs args) {
		return faqRepository.findAll(args);
	}

	@Override
	public Faq findById(Long id) {
		Faq faq = faqRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});

		return faq;
	}

	@Override
	public Faq updateFaq(Long id, Map<String, Object> requestBody) {
		Faq faq = faqRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});
		RestUtil.applyPatch(faq, requestBody, Faq.class);
		return faqRepository.save(faq);
	}

	@Override
	public void removeFaq(Long faqId) {
		faqRepository.deleteById(faqId);
	}

	@Override
	public void updateFaqPublishStatus(FaqDTO requestBody) {
		log.info("updateFaqPublishStatus");
		requestBody.getIds().stream().forEach(id -> {
			log.info("id {}", id);
			Faq faq = faqRepository.findById(id).orElseThrow(() -> {
				throw new SportstechException(HttpStatus.NOT_FOUND,
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
								.getBody());
			});
			faq.setPublish(requestBody.getPublish());
			faqRepository.save(faq);
		});
	}

}
