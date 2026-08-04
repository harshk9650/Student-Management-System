package com.college.sms.exception;

/** Thrown for generic client-side input errors (e.g. wrong current password on change-password). */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
