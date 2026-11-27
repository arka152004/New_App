package com.demo.Tracker_Big_project.RankTracker;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RankTracker {
    private final SearchApiClient searchApi;
    private final String domain;

    private static final Logger log = LoggerFactory.getLogger(RankTracker.class);

    public RankTracker(SearchApiClient searchApi,@Value("${tracker.domain}") String domain) {
        this.searchApi = searchApi;
        this.domain = domain;
    }

    public void check(String keyword){
        Integer position = searchApi.top100(keyword).stream()
                .filter(result -> result.domain() != null
                       && (result.domain().equals(domain) || result.domain().endsWith("." + domain)))
                .map(SearchApiClient.Result::position)
                .findFirst().orElse(null);

        log.info("Position for keywords {} on domain {}: {}",keyword,domain,position==null?"Not in top 100":"#"+position);
    }
}
