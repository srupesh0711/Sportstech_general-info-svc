package com.sportstech.generalinfo.service.impl;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.config.util.RestUtil;
import com.sportstech.generalinfo.repository.BannerRepository;
import com.sportstech.generalinfo.service.BannerService;
import com.sportstech.model.generalinfo.Banner;

@Service
public class BannerServiceImpl implements BannerService {

	@Autowired
	private BannerRepository bannerRepository;

	@Override
	public Banner createBanner(Banner request) {
		String contentAccessTypeAggregate = request.getContentAccessTypes().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		request.setContentAccessTypeSearch(contentAccessTypeAggregate);

		String contentAccessSubTypeAggregate = request.getContentAccessSubTypes().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		request.setContentAccessSubTypeSearch(contentAccessSubTypeAggregate);

		String supportedClientsAggregate = request.getSupportedClients().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		request.setSupportedClientSearch(supportedClientsAggregate);

		return bannerRepository.save(request);
	}

	@Override
	public Banner updateBanner(Long bannerId, Map<String, Object> requestBody) {
		Banner banner = getBanner(bannerId);
		RestUtil.applyPatch(banner, requestBody, Banner.class);

		String contentAccessTypeAggregate = banner.getContentAccessTypes().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		banner.setContentAccessTypeSearch(contentAccessTypeAggregate);

		String contentAccessSubTypeAggregate = banner.getContentAccessSubTypes().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		banner.setContentAccessSubTypeSearch(contentAccessSubTypeAggregate);

		String supportedClientsAggregate = banner.getSupportedClients().stream().distinct()
				.map(type -> String.format("{%s}", type)).collect(Collectors.joining(", "));
		banner.setSupportedClientSearch(supportedClientsAggregate);

		return bannerRepository.save(banner);
	}

	private Banner getBanner(Long bannerId) {
		return bannerRepository.findById(bannerId).orElseThrow(() -> {
			throw new ResourceNotFoundException(String.format("Unable to find banner %s", bannerId));
		});
	}

	@Override
	public Page<Banner> find(SptRsqlArgs args) {
		return bannerRepository.findAll(args);
	}

	@Override
	public Banner findById(Long bannerId) {
		return bannerRepository.findById(bannerId).orElseThrow(() -> {
			throw new ResourceNotFoundException(String.format("Unable to find banner plan %s", bannerId));
		});
	}

}
