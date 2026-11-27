package com.demo.Tracker_Big_project.RankTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import javax.xml.transform.Result;
import java.util.List;

@Component
public class SearchApiClient {
    private final RestClient restClient;

    private String API_KEY;

    public SearchApiClient(RestClient.Builder builder,
                           @Value("&{search.api-key}") String API_KEY) {
        this.restClient = builder
                .baseUrl("https://www.searchapi.io/api/v1/search")
                .defaultHeader("Authorization", API_KEY)
                .build();
    }

    public List<Result> top100(String keyword) {
        Responce responce=restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("engine","google_rank_tracking")
                        .queryParam("q",keyword)
                        .build())
                .retrieve()
                .body(Responce.class);
        return responce.organicResult() == null ? List.of()
                :responce.organicResult();
    }


    record Responce(@JsonProperty("organic_results") List<Result> organicResult){

    }
    record Result(int position,String Link,String domain){

    }
}

//
//HttpUrl.Builder urlBuilder = HttpUrl.get("https://www.searchapi.io/api/v1/search").newBuilder();
//urlBuilder.addQueryParameter("engine", "google_rank_tracking");
//urlBuilder.addQueryParameter("q", "rank tracker");
//urlBuilder.addQueryParameter("api_key", "rgi5cnHCivuxSzgdx8E7NMPV");