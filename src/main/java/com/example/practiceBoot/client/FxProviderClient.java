package com.example.practiceBoot.client;

import com.example.practiceBoot.exceptions.FxClientException;
import com.example.practiceBoot.model.FxProviderResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.concurrent.CompletableFuture;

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
                .exchange((clientRequest, clientResponse) ->
                {
                    if (clientResponse.getStatusCode().isError()){
                        throw new FxClientException("Fx service is down");
                    }
                   return clientResponse.bodyTo(FxProviderResponse.class);
                });
            }
}
