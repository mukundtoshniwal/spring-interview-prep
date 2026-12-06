package com.example.practiceBoot.config;

import com.example.practiceBoot.config.properties.FxConfigProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import javax.sql.PooledConnectionBuilder;

@Configuration
public class RestClientConfig {

    private final FxConfigProperties fxConfigProperties;

    public RestClientConfig(FxConfigProperties fxConfigProperties) {
        this.fxConfigProperties = fxConfigProperties;
    }

    @Bean
    public RestClient fxRestClient(RestClient.Builder restClientBuilder){
        SimpleClientHttpRequestFactory simpleClientHttpRequestFactory = new SimpleClientHttpRequestFactory();
        simpleClientHttpRequestFactory.setReadTimeout(fxConfigProperties.readTimout());
        simpleClientHttpRequestFactory.setConnectTimeout(fxConfigProperties.connectTimout());
        return restClientBuilder.baseUrl(fxConfigProperties.baseUrl())
                .requestFactory(simpleClientHttpRequestFactory).build();
    }
}
