package com.example.exception;

/**
 * Custom exception for notification-related errors
 * 
 * This exception is thrown when notification sending fails
 * It helps distinguish notification errors from other application errors
 */
public class NotificationException extends RuntimeException {
    
    public NotificationException(String message) {
        super(message);
    }
    
    public NotificationException(String message, Throwable cause) {
        super(message, cause);
    }
}
