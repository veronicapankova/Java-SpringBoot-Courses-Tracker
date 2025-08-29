package com.coursestracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.coursestracker")
public class CoursesTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoursesTrackerApplication.class, args);
	}
}

