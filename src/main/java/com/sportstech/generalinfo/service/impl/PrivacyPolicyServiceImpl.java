package com.sportstech.generalinfo.service.impl;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sportstech.config.exception.SportstechException;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.util.AuthUtil;
import com.sportstech.config.util.RestUtil;
import com.sportstech.generalinfo.dto.UserPolicyAcceptRequestDTO;
import com.sportstech.generalinfo.dto.UserPolicyAcceptanceViewDTO;
import com.sportstech.generalinfo.repository.PrivacyPolicyRepository;
import com.sportstech.generalinfo.repository.UserPolicyAcceptanceRepository;
import com.sportstech.generalinfo.service.PrivacyPolicyService;
import com.sportstech.model.generalinfo.PrivacyPolicy;
import com.sportstech.model.generalinfo.UserPolicyAcceptance;
import com.sportstech.model.user.User;

@Service
public class PrivacyPolicyServiceImpl implements PrivacyPolicyService {

	@Value("${policy.publisher.emails}")
	private List<String> policyPublisherEmails;

	@Autowired
	private PrivacyPolicyRepository privacyPolicyRepository;

	@Autowired
	private UserPolicyAcceptanceRepository userPolicyAcceptanceRepository;

	@Override
	public PrivacyPolicy createPolicy(PrivacyPolicy req) {
		PrivacyPolicy policy = privacyPolicyRepository.save(req);
		return policy;
	}

	@Override
	public Page<PrivacyPolicy> find(SptRsqlArgs args) {
		return privacyPolicyRepository.findAll(args);
	}

	@Override
	public PrivacyPolicy findById(Long policyId) {
		return getById(policyId);
	}

	@Override
	public PrivacyPolicy updatePolicy(Long policyId, Map<String, Object> requestBody) {
		PrivacyPolicy policy = getById(policyId);
		if (policy.isPublished()) {
			throw new SportstechException(HttpStatus.BAD_REQUEST, "Cannot update published policy");
		}
		RestUtil.applyPatch(policy, requestBody, PrivacyPolicy.class);
		return privacyPolicyRepository.save(policy);

	}

	@Override
	public String deletePolicy(Long policyId) {
		PrivacyPolicy policy = getById(policyId);
		if (policy.isPublished()) {
			throw new SportstechException(HttpStatus.BAD_REQUEST, "Cannot delete published policy");
		}
		privacyPolicyRepository.deleteById(policyId);
		return "Deleted Successfully";
	}

	@Override
	public PrivacyPolicy publishPolicy(Long policyId) {
		PrivacyPolicy policy = getById(policyId);
		if (policy.isPublished()) {
			throw new SportstechException(HttpStatus.BAD_REQUEST, "Policy is already published");
		}
		if (!policyPublisherEmails.contains(AuthUtil.getUserPrincipal().getEmail())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN,
					"Unauthorized: Logged-in email is not allowed to perform this action.");
		}

		policy.setPublished(true);
		policy.setPublishedDate(Instant.now());
		policy.setPublishedBy(AuthUtil.getUserPrincipal().getUserId());
		return privacyPolicyRepository.save(policy);
	}

	@Override
	public PrivacyPolicy getLatestPublishedPolicy() {
		return privacyPolicyRepository.getLatestPublished();
	}

	@Override
	public UserPolicyAcceptanceViewDTO checkUserPolicyAcceptance() {
		Boolean hasAccepted = userPolicyAcceptanceRepository
				.hasUserAcceptedLatestPolicy(AuthUtil.getUserPrincipal().getUserId());
		if (hasAccepted || !AuthUtil.getUserPrincipal().getIsAdminUser()) {
			return UserPolicyAcceptanceViewDTO.builder().accepted(true).build();
		}
		return UserPolicyAcceptanceViewDTO.builder().accepted(false).privacyPolicy(getLatestPublishedPolicy()).build();
	}

	@Override
	public String updateUserAcceptance(UserPolicyAcceptRequestDTO req) {
		UserPolicyAcceptance entity = new UserPolicyAcceptance();
		entity.setAcceptanceDate(Instant.now());
		entity.setPolicy(
				req.getPolicyId() != null ? PrivacyPolicy.builder().id(req.getPolicyId()).build() : getLatestPublishedPolicy());
		entity.setUser(User.builder().id(AuthUtil.getUserPrincipal().getUserId()).build());
		userPolicyAcceptanceRepository.save(entity);
		return "Success";
	}

	private PrivacyPolicy getById(Long policyId) {
		return privacyPolicyRepository.findById(policyId).orElseThrow(() -> {
			throw new ResourceNotFoundException(String.format("Unable to find privacy policy %s", policyId));
		});
	}

}
