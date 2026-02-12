package com.example.service;

/**
 * Service interface for sending notifications
 * 
 * This abstraction allows for multiple implementations:
 * - Console/Log-based notifications (for testing)
 * - Email notifications
 * - SMS notifications
 * - Push notifications
 * - etc.
 */
public interface NotificationService {
    
    /**
     * Sends a notification
     * 
     * @throws com.example.scheduler.exception.NotificationException if sending fails
     */
    void sendNotification();
    
    /**
     * Gets the notification type/name for logging purposes
     * 
     * @return the type of notification service
     */
    String getNotificationType();
}
