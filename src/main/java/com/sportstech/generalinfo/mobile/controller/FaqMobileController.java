package com.sportstech.generalinfo.mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsql;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.response.MobileResponseData;
import com.sportstech.config.response.Response;
import com.sportstech.generalinfo.mobile.service.FaqMobileService;
import com.sportstech.model.generalinfo.Faq;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class FaqMobileController {

	@Autowired
	private FaqMobileService faqMobileService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@GetMapping(value = { "/mobile/faq/", "/mobile/faq" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<Page<Faq>>> allFaq(@SptRsql(Faq.class) SptRsqlArgs args) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faqMobileService.find(args), null);
	}

	@GetMapping(value = { "/mobile/faq/{faqId}/", "/mobile/faq/{faqId}" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<Faq>> getOneFaq(@PathVariable("faqId") Long faqId) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, faqMobileService.findById(faqId), null);
	}

}
