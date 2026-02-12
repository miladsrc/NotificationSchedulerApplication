package com.example.service;

import com.example.exception.NotificationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Console-based implementation of NotificationService
 * 
 * This implementation simulates sending notifications by logging to console
 * In production, this would be replaced with actual notification logic
 * (email, SMS, push notifications, etc.)
 */
@Slf4j
@Service
public class ConsoleNotificationService implements NotificationService {
    
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Simulates sending a notification by logging to console
     * 
     * In a real application, this method would:
     * - Connect to an email service (e.g., SendGrid, AWS SES)
     * - Call an SMS API (e.g., Twilio)
     * - Send push notifications via Firebase/APNs
     * - Save notification to database for tracking
     */
    @Override
    public void sendNotification() {
        try {
            String timestamp = LocalDateTime.now().format(FORMATTER);
            
            log.info("═══════════════════════════════════════════════════════");
            log.info("📬 NOTIFICATION TRIGGERED");
            log.info("   Timestamp: {}", timestamp);
            log.info("   Type: Console/Log Notification");
            log.info("   Status: ✅ Successfully sent");
            log.info("═══════════════════════════════════════════════════════");
            
            // Simulate some processing time (remove in production)
            simulateProcessing();
            
        } catch (Exception e) {
            log.error("❌ Failed to send notification", e);
            throw new NotificationException("Failed to send console notification", e);
        }
    }
    
    @Override
    public String getNotificationType() {
        return "Console Notification";
    }
    
    /**
     * Simulates notification processing time
     * Remove this in production or replace with actual API calls
     */
    private void simulateProcessing() {
        try {
            Thread.sleep(100); // Simulate 100ms processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Notification processing interrupted", e);
        }
    }
}
