package com.sportstech.generalinfo.mobile.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sportstech.config.exception.SportstechException;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.request.filter.SptRsqlArgs;
import com.sportstech.generalinfo.mobile.service.FaqMobileService;
import com.sportstech.generalinfo.repository.FaqRepository;
import com.sportstech.model.generalinfo.Faq;

@Service
public class FaqMobileServiceImpl implements FaqMobileService {

	@Autowired
	private FaqRepository faqRepository;

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@SuppressWarnings("unchecked")
	@Override
	public Page<Faq> find(SptRsqlArgs args) {
		Specification<Faq> isNotSgymPro = (root, query, builder) -> builder
				.not(builder.isMember("SGYM_PRO", root.get("applicableClients")));
		Specification<Faq> spec = isNotSgymPro.and((Specification<Faq>) args.getSpec());
		return faqRepository.findAll(spec, args.getPageable());
	}

	@Override
	public Faq findById(Long id) {
		Faq faq = faqRepository.findById(id).orElseThrow(() -> {
			throw new SportstechException(HttpStatus.NOT_FOUND,
					systemMessageHandler
							.getSystemMessage(SystemMessageCodeConstants.FEEDBACK_NOT_FOUND, SystemMessageScopeConstants.FEEDBACK)
							.getBody());
		});

		return faq;
	}

}
