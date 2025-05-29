package com.sportstech.generalinfo.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.dto.UserPolicyAcceptRequestDTO;
import com.sportstech.generalinfo.dto.UserPolicyAcceptanceViewDTO;
import com.sportstech.model.generalinfo.PrivacyPolicy;

public interface PrivacyPolicyService {

	PrivacyPolicy createPolicy(PrivacyPolicy req);

	Page<PrivacyPolicy> find(SptRsqlArgs args);

	PrivacyPolicy findById(Long policyId);

	PrivacyPolicy updatePolicy(Long policyId, Map<String, Object> requestBody);

	String deletePolicy(Long policyId);

	PrivacyPolicy publishPolicy(Long policyId);

	PrivacyPolicy getLatestPublishedPolicy();

	UserPolicyAcceptanceViewDTO checkUserPolicyAcceptance();

	String updateUserAcceptance(UserPolicyAcceptRequestDTO req);

}
