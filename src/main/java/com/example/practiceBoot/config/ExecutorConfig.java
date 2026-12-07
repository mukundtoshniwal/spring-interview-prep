package com.example.practiceBoot.config;

import com.example.practiceBoot.model.FxProviderResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.*;

@Configuration
public class ExecutorConfig {

    @Bean
    public ExecutorService fxClientExecutor() {
        return Executors.newCachedThreadPool();
    }
}
