package com.Exception;


public class UserNotFound extends RuntimeException {
    public UserNotFound(String Message) {
        super(Message);
    }
}
