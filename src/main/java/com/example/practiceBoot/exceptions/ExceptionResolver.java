package com.example.practiceBoot.exceptions;

import com.example.practiceBoot.model.PaymentErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionResolver {

    @ExceptionHandler(PaymentNotFoundException.class)
    public ProblemDetail handlePaymentNotFoundException(){

        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, "Payment Not Found");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handlePValidationException(MethodArgumentNotValidException exception){

        FieldError fieldError = exception.getFieldError();
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, fieldError.getDefaultMessage());
    }
}
