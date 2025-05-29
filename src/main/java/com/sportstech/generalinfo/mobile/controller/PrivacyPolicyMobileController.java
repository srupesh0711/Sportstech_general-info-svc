package com.sportstech.generalinfo.mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.response.Response;
import com.sportstech.config.response.StandardResponseData;
import com.sportstech.generalinfo.dto.UserPolicyAcceptRequestDTO;
import com.sportstech.generalinfo.dto.UserPolicyAcceptanceViewDTO;
import com.sportstech.generalinfo.service.PrivacyPolicyService;
import com.sportstech.model.generalinfo.PrivacyPolicy;

@RestController
public class PrivacyPolicyMobileController {

	@Autowired
	private PrivacyPolicyService privacyPolicyService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@GetMapping(value = { "/privacy-policy/latest/", "/privacy-policy/latest" })
	@JsonView(Views.AppDetailedWithoutNested.class)
	public ResponseEntity<StandardResponseData<PrivacyPolicy>> getLatestPolicy() {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.getLatestPublishedPolicy());
	}

	@GetMapping(value = { "/user-privacy-acceptance", "/user-privacy-acceptance" })
	@JsonView(Views.AppDetailedWithoutNested.class)
	public ResponseEntity<StandardResponseData<UserPolicyAcceptanceViewDTO>> hasUserAcceptedPolicy() {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.checkUserPolicyAcceptance());
	}

	@PostMapping(value = { "/user-privacy-acceptance", "/user-privacy-acceptance/" })
	public ResponseEntity<StandardResponseData<String>> addPolicy(@RequestBody UserPolicyAcceptRequestDTO request)
			throws Exception {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.updateUserAcceptance(request));
	}

}
