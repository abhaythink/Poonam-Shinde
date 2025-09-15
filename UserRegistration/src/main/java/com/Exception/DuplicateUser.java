package com.Exception;

public class DuplicateUser extends RuntimeException {
    public DuplicateUser(String Message) {
        super(Message);
    }
}
