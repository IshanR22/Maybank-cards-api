package com.maybank.cards.external;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;


@Service
public class ExternalApiService {

    private static final Logger log = LoggerFactory.getLogger(ExternalApiService.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public ExternalApiService(RestTemplate restTemplate,
                              @Value("${external.api.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public Map<String, Object> getPost(Long id) {
        String url = baseUrl + "/posts/" + id;
        log.info("Calling 3rd-party API: {}", url);

        ExternalPostDto post = restTemplate.getForObject(url, ExternalPostDto.class);
        log.info("3rd-party API responded for post id={}", id);

        
        return Map.of(
                "source", "JSONPlaceholder (3rd-party)",
                "proxiedBy", "maybank-cards-api",
                "data", post
        );
    }
}
