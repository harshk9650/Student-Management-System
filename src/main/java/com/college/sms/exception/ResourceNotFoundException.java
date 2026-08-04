package com.college.sms.exception;

/** Thrown whenever a requested entity (User, Student, ...) cannot be found by id. */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
