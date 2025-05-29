package com.sportstech.generalinfo.dto;

import com.sportstech.model.generalinfo.PrivacyPolicy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserPolicyAcceptanceViewDTO {

	@Builder.Default
	private boolean accepted = true;

	private PrivacyPolicy privacyPolicy;

}
