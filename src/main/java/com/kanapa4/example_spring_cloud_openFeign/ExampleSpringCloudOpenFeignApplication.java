package com.kanapa4.example_spring_cloud_openFeign;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ExampleSpringCloudOpenFeignApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExampleSpringCloudOpenFeignApplication.class, args);
	}

}
