package com.example.practiceBoot.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "fx.provider")
public record FxConfigProperties (

    String baseUrl,
    Duration connectTimeout,
    Duration readTimeout
){}
