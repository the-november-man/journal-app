package com.november.journalApp.service;

import com.november.journalApp.api.response.QuotesResponse;
import com.november.journalApp.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class QuotesService {

    @Value("${quotes.api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;

    public String getQuote() {
        QuotesResponse quoteResponse = redisService.get("quote_of_the_day", QuotesResponse.class);
        if (quoteResponse != null) {
            return quoteResponse.getQuote();
        } else {
            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.set("x-api-key", apiKey);

            // Create the request entity with headers
            HttpEntity<String> entity = new HttpEntity<>(headers);

            // Make the request
            ResponseEntity<List<QuotesResponse>> response = restTemplate.exchange(
                    appCache.APP_CACHE.get(AppCache.keys.QUOTES_API.toString()),
                    HttpMethod.GET,       // or POST, PUT, etc.
                    entity,
                    new ParameterizedTypeReference<List<QuotesResponse>>() {
                    }  //response type
            );

            // Storing the quote in cache for 12 hours
            if(response.getBody() != null) {
                redisService.set("quote_of_the_day", response.getBody().get(0).getQuote(), 43200L);
            }

            return response.getBody() != null ? response.getBody().get(0).getQuote() : null;
        }
    }
}
