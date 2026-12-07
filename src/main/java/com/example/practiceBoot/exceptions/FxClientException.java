package com.example.practiceBoot.exceptions;

import java.util.UUID;

public class FxClientException extends RuntimeException {

    public FxClientException() {
    }

    public FxClientException(UUID paymentId) {

    }

    public FxClientException(String fxServiceIsDown) {
        super(fxServiceIsDown);
    }
}
