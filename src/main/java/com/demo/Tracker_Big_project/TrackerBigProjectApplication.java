package com.demo.Tracker_Big_project;

import com.demo.Tracker_Big_project.RankTracker.RankTracker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TrackerBigProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrackerBigProjectApplication.class, args);
	}

	@Bean
	CommandLineRunner tryIt(RankTracker rankTracker){
		return args ->rankTracker.check("Spring boot tutorial");

	}

}
