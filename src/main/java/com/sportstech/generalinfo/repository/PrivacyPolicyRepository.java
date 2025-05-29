package com.sportstech.generalinfo.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.model.generalinfo.PrivacyPolicy;

@RepositoryRestResource(exported = false)
public interface PrivacyPolicyRepository extends SportstechRepository<PrivacyPolicy, Long> {

	@Query(value = "SELECT * FROM privacy_policy WHERE published = true ORDER BY published_date DESC LIMIT 1", nativeQuery = true)
	PrivacyPolicy getLatestPublished();

}
