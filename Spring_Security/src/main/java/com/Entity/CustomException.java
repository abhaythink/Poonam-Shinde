package com.Entity;

import com.Exception.DuplicateUsername;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class CustomException {
    @ExceptionHandler(DuplicateUsername.class)
    public ResponseEntity<ErrorResponce> duplicateusername(DuplicateUsername du, WebRequest webRequest) {
        ErrorResponce errorResponce = new ErrorResponce(du.getMessage(), webRequest.getDescription(false), "DUPLICATE USERNAME FOUND");
        return new ResponseEntity<>(errorResponce, HttpStatus.CONFLICT);
    }

}
