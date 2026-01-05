package com.example.dataanalysis;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class AlphaVantageClient {

    private final RestClient restClient;
    private final String apiKey;

    public AlphaVantageClient(@Value("${alphavantage.apiKey}") String apiKey) {
        this.restClient = RestClient.create();
        this.apiKey = apiKey;
    }

    public JsonNode fetchDaily(String symbol) {
        String url = UriComponentsBuilder
                .fromHttpUrl("https://www.alphavantage.co/query")
                .queryParam("function", "TIME_SERIES_DAILY")
                .queryParam("symbol", symbol)
                .queryParam("apikey", apiKey)
                .toUriString();

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(JsonNode.class);
    }
}
