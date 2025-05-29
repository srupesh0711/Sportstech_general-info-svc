package com.sportstech.generalinfo.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.model.generalinfo.UserPolicyAcceptance;

@RepositoryRestResource(exported = false)
public interface UserPolicyAcceptanceRepository extends SportstechRepository<UserPolicyAcceptance, Long> {

	@Query(value = """
			SELECT CASE
			         WHEN upa.user_id IS NOT NULL THEN TRUE
			         ELSE FALSE
			       END AS accepted
			FROM privacy_policy pp
			LEFT JOIN user_policy_acceptance upa
			  ON pp.id = upa.policy_id AND upa.user_id = :userId
			WHERE pp.published = TRUE
			ORDER BY pp.published_date DESC
			LIMIT 1
			""", nativeQuery = true)
	boolean hasUserAcceptedLatestPolicy(Long userId);

}
