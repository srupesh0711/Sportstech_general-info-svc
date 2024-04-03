package com.sportstech.generalinfo.mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
import com.sportstech.generalinfo.service.BannerService;
import com.sportstech.model.generalinfo.Banner;

@RestController
public class BannerMobileController {

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private BannerService bannerService;

	@GetMapping(value = { "/mobile/banner/", "/mobile/banner" })
	@JsonView(Views.AppDetailed.class)
	public ResponseEntity<MobileResponseData<Page<Banner>>> allBanners(@SptRsql(Banner.class) SptRsqlArgs args) {
		return Response
				.standardMobile(
						systemMessageHandler
								.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL).getBody(),
						HttpStatus.OK, bannerService.find(args), null);
	}

}
