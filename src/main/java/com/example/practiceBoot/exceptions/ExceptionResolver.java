
package com.example.practiceBoot.exceptions;

import com.example.practiceBoot.model.ValidationError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;

@RestControllerAdvice
public class ExceptionResolver extends ResponseEntityExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(ExceptionResolver.class);

    // Business exception
    @ExceptionHandler(PaymentNotFoundException.class)
    public ProblemDetail handlePaymentNotFoundException(
            PaymentNotFoundException ex) {

        return buildProblem(
                HttpStatus.NOT_FOUND,
                "PAYMENT_NOT_FOUND",
                "Payment not found"
        );
    }

    // Bean Validation failure
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        List<ValidationError> errors = ex.getFieldErrors()
                .stream()
                .map(error -> new ValidationError(
                        error.getField(),
                        error.getDefaultMessage()
                ))
                .toList();

        ProblemDetail problem = buildProblem(
                status,
                "VALIDATION_FAILED",
                "Request validation failed"
        );

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }

    // Malformed JSON, unsupported enum or invalid request body
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        ProblemDetail problem = buildProblem(
                status,
                "INVALID_REQUEST_BODY",
                "Request body is malformed or contains invalid values"
        );

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }

    // Invalid path variable or request parameter type
    @Override
    protected ResponseEntity<Object> handleTypeMismatch(
            TypeMismatchException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        ProblemDetail problem = buildProblem(
                status,
                "INVALID_PARAMETER",
                "Invalid request parameter"
        );

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }

    // Common ProblemDetail construction
    private ProblemDetail buildProblem(
            HttpStatusCode status,
            String code,
            String detail) {

        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(status, detail);

        problem.setProperty("code", code);

        return problem;
    }
}
