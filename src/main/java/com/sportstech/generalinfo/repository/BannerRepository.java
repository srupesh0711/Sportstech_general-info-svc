package com.sportstech.generalinfo.repository;

import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.model.generalinfo.Banner;

@RepositoryRestResource(exported = false)
public interface BannerRepository extends SportstechRepository<Banner, Long> {

}
