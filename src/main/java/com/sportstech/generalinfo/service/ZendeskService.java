package com.sportstech.generalinfo.service;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sportstech.config.util.AuthUtil;
import com.sportstech.generalinfo.dto.FeedbackDTO;
import com.sportstech.generalinfo.dto.zendesk.Comment;
import com.sportstech.generalinfo.dto.zendesk.Followers;
import com.sportstech.generalinfo.dto.zendesk.Requester;
import com.sportstech.generalinfo.dto.zendesk.Ticket;
import com.sportstech.generalinfo.dto.zendesk.ZendeskDTO;
import com.sportstech.generalinfo.feedback.dto.FeedbackUserDTO;
import com.sportstech.generalinfo.repository.FeedbackRepository;
import com.sportstech.model.generalinfo.Feedback;
import com.sportstech.model.user.User;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ZendeskService {

	@Autowired
	private FeedbackRepository feedbackRepository;

	@Value("${zendesk.base.url}${zendesk.create.ticket.api}")
	private String ZENDESK_CREATE_FEEDBACK_API;

	@Value("${zendesk.base.url}${zendesk.update.ticket.api}")
	private String ZENDESK_UPDATE_FEEDBACK_API;

	@Value("${zendesk.auth.bearer.userName}")
	private String ZENDESK_USERNAME;

	@Value("${zendesk.auth.bearer.password}")
	private String ZENDESK_PASSWORD;

	@Value("${zendesk.follower.email}")
	private String ZENDESK_FOLLOWER_EMAIL;

	@Value("${zendesk.follower.action}")
	private String ZENDESK_FOLLOWER_ACTION;

	@Value("${zendesk.assignee.email}")
	private String ZENDESK_ASSIGNEE_EMAIL;

	@Value("${zendesk.ticket.url}")
	private String ZENDESK_TICKET_URL;

	@Autowired
	private RestTemplate restTemplate;

	public String send(FeedbackDTO request) {
		try {
			List<String> tags;
			switch (request.getIssueType()) {
				case "Bug":
					tags = Arrays.asList("STL_bug");
					break;
				case "Feedback":
					tags = Arrays.asList("STL_feedback");
					break;
				case "Subscription":
					tags = Arrays.asList("STL_subscription");
					break;
				default:
					tags = Arrays.asList("STL_bug");
			}
			Long userId = AuthUtil.getUserPrincipal().getUserId();

			Feedback feedback = Feedback.builder().email(request.getEmail()).comment(request.getComment())
					.versionCode(request.getVersionCode()).deviceCategory(request.getDeviceCategory())
					.appVersion(request.getAppVersion()).deviceType(request.getDeviceType()).application(request.getApplication())
					.issueType(request.getIssueType()).tags(tags).type(request.getType()).issueReason(request.getIssueReason())
					.name(request.getName()).country(request.getCountry()).imageLists(request.getImageLists())
					.videoLists(request.getVideoLists()).userId(User.builder().id(userId).build()).build();

			Optional<Feedback> feedbackExist = feedbackRepository.checkExistFeedback(request.getEmail());
			Long zendeskTicketNumber = (long) 1;
			String status = "new";
			if (!feedbackExist.isEmpty()) {
				zendeskTicketNumber = feedbackExist.get().getZendeskTicketCount() + 1;
				status = "open";
			}

			feedback.setZendeskTicketCount(zendeskTicketNumber);
			Feedback feedbackDetails = feedbackRepository.save(feedback);

			String subject = (new StringBuilder()).append(zendeskTicketNumber).append("-").append(request.getType())
					.append(" - ").append(request.getEmail()).toString();
			String body = (new StringBuilder()).append("Device Category: ").append(request.getDeviceCategory()).append("\n")
					.append("Device Type: ").append(request.getDeviceType()).append("\n").append("Application: ")
					.append(request.getApplication()).append("\n").append("Comment: ").append(request.getComment()).toString();

			Comment comment = Comment.builder().body(body).build();

			if (request.getTitle() != null) {
				subject = (new StringBuilder()).append(zendeskTicketNumber).append("-").append(request.getTitle()).toString();
				comment = Comment.builder().html_body(request.getHtmlBody()).build();
			}

			Followers followersDto = Followers.builder().userEmail(ZENDESK_FOLLOWER_EMAIL).action(ZENDESK_FOLLOWER_ACTION)
					.build();

			List<Followers> followers = new ArrayList<>();
			followers.add(followersDto);

			String userName = request.getName();
			if (Objects.isNull(request.getName())) {
				Optional<FeedbackUserDTO> user = feedbackRepository.checkUserName(request.getEmail());
				if (user.isPresent() && user.get().getName() != null) {
					userName = user.get().getName();
				} else {
					userName = request.getEmail();
				}
			}
			Requester requester = Requester.builder().name(userName).email(request.getEmail()).build();

			Ticket ticket = Ticket.builder().assignee_email(ZENDESK_ASSIGNEE_EMAIL).subject(subject).priority("high")
					.custom_status_id(123l).status(status).followers(followers).comment(comment).tags(tags).requester(requester)
					.build();

			ZendeskDTO zendeskDto = ZendeskDTO.builder().ticket(ticket).build();
			Map<Object, Object> result;
			if (feedbackExist.isPresent() && feedbackExist.get().getZendeskId() != null) {
				result = invokeZendeskUpdateAPI(zendeskDto, feedbackExist.get().getZendeskId());
			} else {
				result = invokeZendeskAPI(zendeskDto);
			}

			Map<Object, Object> ticketMap = new HashMap<>();
			ticketMap = (Map<Object, Object>) result.get("ticket");
			String ticketId = ticketMap.get("id").toString();
			if (ticketId != null) {
				String url = (new StringBuilder()).append(ZENDESK_TICKET_URL).append(ticketId).toString();

				Optional<Feedback> details = feedbackRepository.findById(feedbackDetails.getId());
				details.get().setTicketUrl(url);
				details.get().setZendeskId(Long.parseLong(ticketId));
				details.get().setZendeskTicketCount(zendeskTicketNumber);
				feedbackRepository.save(details.get());
			}

		} catch (Exception e) {
			log.info("Error during create ticket process: {}", e);
			throw e;
		}
		return "create ticket";
	}

	@SuppressWarnings("rawtypes")
	private Map<Object, Object> invokeZendeskAPI(ZendeskDTO zendeskDTO) {
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Type", "application/json");
			String auth = ZENDESK_USERNAME + ":" + ZENDESK_PASSWORD;
			byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")), false);
			String authHeader = "Basic " + new String(encodedAuth);
			headers.add("Authorization", authHeader);
			headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
			HttpEntity<ZendeskDTO> request = new HttpEntity<>(zendeskDTO, headers);
			ResponseEntity<Map> response = restTemplate.exchange(ZENDESK_CREATE_FEEDBACK_API, HttpMethod.POST, request,
					Map.class);
			return response.getBody();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("rawtypes")
	private Map<Object, Object> invokeZendeskUpdateAPI(ZendeskDTO zendeskDTO, Long id) {
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Type", "application/json");
			String auth = ZENDESK_USERNAME + ":" + ZENDESK_PASSWORD;
			byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")), false);
			String authHeader = "Basic " + new String(encodedAuth);
			headers.add("Authorization", authHeader);
			headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
			HttpEntity<ZendeskDTO> request = new HttpEntity<>(zendeskDTO, headers);
			String zendesk_url = (new StringBuilder()).append(ZENDESK_UPDATE_FEEDBACK_API).append(id).toString();
			ResponseEntity<Map> response = restTemplate.exchange(zendesk_url, HttpMethod.PUT, request, Map.class);
			return response.getBody();
		} catch (Exception e) {
			throw e;
		}
	}

}
