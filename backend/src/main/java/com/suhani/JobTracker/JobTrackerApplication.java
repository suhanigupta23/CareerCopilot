package com.suhani.JobTracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude ={
	org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
},
scanBasePackages="com.suhani.JobTracker"
)
public class JobTrackerApplication {
	public static void main(String[] args) {
		SpringApplication.run(JobTrackerApplication.class, args);
	}

}
