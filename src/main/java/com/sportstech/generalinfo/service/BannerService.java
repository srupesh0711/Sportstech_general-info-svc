package com.sportstech.generalinfo.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.model.generalinfo.Banner;

public interface BannerService {

	Banner createBanner(Banner request);

	Banner findById(Long bannerId);

	Banner updateBanner(Long bannerId, Map<String, Object> requestBody);

	Page<Banner> find(SptRsqlArgs search);

}
