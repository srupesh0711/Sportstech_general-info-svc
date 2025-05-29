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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsql;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.response.Response;
import com.sportstech.config.response.StandardResponseData;
import com.sportstech.generalinfo.service.PrivacyPolicyService;
import com.sportstech.model.generalinfo.PrivacyPolicy;

@RestController
@RequestMapping("/privacy-policy")
public class PrivacyPolicyController {

	@Autowired
	private PrivacyPolicyService privacyPolicyService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@PostMapping(value = { "/", "" })
	public ResponseEntity<StandardResponseData<PrivacyPolicy>> addPolicy(@RequestBody PrivacyPolicy request)
			throws Exception {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.createPolicy(request));
	}

	@GetMapping(value = { "/", "" })
	@JsonView(Views.CmsSummarized.class)
	public ResponseEntity<StandardResponseData<Page<PrivacyPolicy>>> allPolicies(
			@SptRsql(PrivacyPolicy.class) SptRsqlArgs args) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.find(args));
	}

	@GetMapping(value = { "/{policyId}/", "/{policyId}" })
	@JsonView(Views.CmsDetailedWithoutNested.class)
	public ResponseEntity<StandardResponseData<PrivacyPolicy>> getOnePolicy(@PathVariable("policyId") Long policyId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.findById(policyId));
	}

	@PatchMapping(value = { "/{policyId}/", "/{policyId}" })
	@JsonView(Views.CmsDetailedWithoutNested.class)
	public ResponseEntity<StandardResponseData<PrivacyPolicy>> updatePolicy(@PathVariable("policyId") Long policyId,
			@RequestBody Map<String, Object> requestBody) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.updatePolicy(policyId, requestBody));
	}

	@DeleteMapping(value = { "/{policyId}/", "/{policyId}" })
	public ResponseEntity<StandardResponseData<String>> removeFaq(@PathVariable("policyId") Long policyId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.deletePolicy(policyId));
	}

	@PatchMapping(value = { "/{policyId}/publish/", "/{policyId}/publish" })
	@JsonView(Views.Base.class)
	public ResponseEntity<StandardResponseData<PrivacyPolicy>> publsihPolicy(@PathVariable("policyId") Long policyId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, privacyPolicyService.publishPolicy(policyId));
	}

}
