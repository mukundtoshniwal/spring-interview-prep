package com.example.practiceBoot.client;

import com.example.practiceBoot.model.FxProviderResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FxProviderClient {

    private RestClient fxRestClient;

    public FxProviderClient(RestClient fxRestClient) {
        this.fxRestClient = fxRestClient;
    }

    public FxProviderResponse callFxService() {
        return fxRestClient.get().uri(uriBuilder -> uriBuilder.path("/rates").queryParam("base", "GBP")
                .queryParam("target", "USD")
                .build())
                .retrieve()
                .body(FxProviderResponse.class);
    }
}
