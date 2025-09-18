package com.Exception;

import com.Entity.ErrorResponse;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateProductException.class)
    public ResponseEntity<ErrorResponse> duplicateProductExceptionHandler(DuplicateProductException dpex, WebRequest webRequest) {
        ErrorResponse errorResponse = new ErrorResponse(dpex.getMessage(), webRequest.getDescription(false), "DUPLICATE PRODUCT FOUND");
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> productNotFound(ProductNotFoundException pnf, WebRequest webRequest) {
        ErrorResponse errorResponse = new ErrorResponse(pnf.getMessage(), webRequest.getDescription(false), "PRODUCT NOT FOUND");
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
