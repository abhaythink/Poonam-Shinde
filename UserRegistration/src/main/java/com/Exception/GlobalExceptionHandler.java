package com.Exception;

import com.Entity.ErrorResponce;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validationexception(MethodArgumentNotValidException vex) {
        Map<String, String> errorlist = new HashMap<>();
        vex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errorlist.put(fieldName, message);
        });
        return new ResponseEntity<>(errorlist, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateUser.class)
    public ResponseEntity<ErrorResponce> duplicateUserException(DuplicateUser dp, WebRequest webRequest) {
        ErrorResponce errorResponce = new ErrorResponce(dp.getMessage(), webRequest.getDescription(false), "DUPLICATE USER FOUND");
        return new ResponseEntity<>(errorResponce, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<ErrorResponce> userNotFound(UserNotFound un, WebRequest webRequest) {
        ErrorResponce errorResponce = new ErrorResponce(un.getMessage(), webRequest.getDescription(false), "USER NOT FOUND");
        return new ResponseEntity<>(errorResponce, HttpStatus.NOT_FOUND);
    }

}
