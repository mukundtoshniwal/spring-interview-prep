package com.example.practiceBoot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("fx.provider.base-url")
    private String baseUrl;

    @Bean
    public RestClient fxRestClient(RestClient.Builder restClientBuilder){
        return restClientBuilder.baseUrl(baseUrl).build();
    }
}
