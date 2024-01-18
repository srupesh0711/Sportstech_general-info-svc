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

import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsql;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.response.Response;
import com.sportstech.config.response.StandardResponseData;
import com.sportstech.generalinfo.dto.FaqDTO;
import com.sportstech.generalinfo.service.FaqService;
import com.sportstech.model.generalinfo.Faq;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class FaqController {

	@Autowired
	private FaqService faqService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@PostMapping(value = { "/faq/", "/faq" })
	public ResponseEntity<StandardResponseData<String>> addFaq(@RequestBody Faq request) throws Exception {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faqService.createFaq(request));
	}

	@GetMapping(value = { "/faq/", "/faq" })
	public ResponseEntity<StandardResponseData<Page<Faq>>> allFaq(@SptRsql(Faq.class) SptRsqlArgs args) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faqService.find(args));
	}

	@GetMapping(value = { "/faq/{faqId}/", "/faq/{faqId}" })
	public ResponseEntity<StandardResponseData<Faq>> getOneFaq(@PathVariable("faqId") Long faqId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faqService.findById(faqId));
	}

	@PatchMapping(value = { "/faq/{faqId}/", "/faq/{faqId}" })
	public ResponseEntity<StandardResponseData<Faq>> updateFaq(@PathVariable("faqId") Long faqId,
			@RequestBody Map<String, Object> requestBody) {
		Faq faq = faqService.updateFaq(faqId, requestBody);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faq);
	}

	@DeleteMapping(value = { "/faq/{faqId}/", "/faq/{faqId}" })
	public ResponseEntity<StandardResponseData<Faq>> removeFaq(@PathVariable("faqId") Long faqId) {
		faqService.removeFaq(faqId);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, null);
	}

	@PatchMapping(value = { "/faq/publish", "/faq/publish/" })
	public ResponseEntity<StandardResponseData<String>> updateFaqPublishStatus(@RequestBody FaqDTO request) {
		faqService.updateFaqPublishStatus(request);
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, null);
	}

}
