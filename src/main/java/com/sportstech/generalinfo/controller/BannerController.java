package com.sportstech.generalinfo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.sportstech.config.response.MobileResponseData;
import com.sportstech.config.response.Response;
import com.sportstech.config.response.StandardResponseData;
import com.sportstech.generalinfo.service.BannerService;
import com.sportstech.model.generalinfo.Banner;

@RestController
@RequestMapping("/banner")
public class BannerController {

	@Autowired
	private BannerService bannerService;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@PostMapping(value = { "/", "" })
	public ResponseEntity<StandardResponseData<Banner>> createBanner(@RequestBody Banner request) throws Exception {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, bannerService.createBanner(request));
	}

	@GetMapping(value = { "/{bannerId}/", "/{bannerId}" })
	public ResponseEntity<StandardResponseData<Banner>> getOneBanner(@PathVariable("bannerId") Long bannerId) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, bannerService.findById(bannerId));
	}

	@PatchMapping(value = { "/{bannerId}/", "/{bannerId}" })
	public ResponseEntity<StandardResponseData<Banner>> updateBanner(@PathVariable("bannerId") Long bannerId,
			@RequestBody Map<String, Object> requestBody) {
		return Response
				.standard(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, bannerService.updateBanner(bannerId, requestBody));
	}

	@GetMapping(value = { "/", "" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<Page<Banner>>> allBanners(@SptRsql(Banner.class) SptRsqlArgs args) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, bannerService.find(args), null);
	}

}
