package com.example.practiceBoot;

import com.example.practiceBoot.config.properties.FxConfigProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(FxConfigProperties.class)
public class PracticeBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(PracticeBootApplication.class, args);
	}

}
