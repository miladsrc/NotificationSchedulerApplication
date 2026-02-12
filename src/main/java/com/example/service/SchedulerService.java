package com.example.service;

import com.example.model.ExecutionHistory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SchedulerService {

    private boolean isEnabled = true; // فلگ برای کنترل وضعیت اجرا
    private final List<ExecutionHistory> historyList = new ArrayList<>();

    // --- متدهای جدیدی که کنترلر نیاز داره (و قبلاً نداشتی) ---

    public void startScheduler() {
        this.isEnabled = true;
        logHistory("Scheduler Started Manually", "SUCCESS");
        System.out.println(">>> Scheduler فعال شد.");
    }

    public void stopScheduler() {
        this.isEnabled = false;
        logHistory("Scheduler Stopped Manually", "WARNING");
        System.out.println(">>> Scheduler متوقف شد.");
    }

    public boolean isSchedulerEnabled() {
        return this.isEnabled;
    }

    // --- لاجیک اصلی زمان‌بندی ---

    @Scheduled(fixedRate = 5000) // هر ۵ ثانیه
    public void scheduledTask() {
        if (!isEnabled) {
            // اگر غیرفعال بود، هیچ کاری نکن
            return;
        }
        executeTask();
    }

    // این متد هم برای اجرای خودکار استفاده میشه هم دستی (توسط دکمه)
    public void executeTask() {
        System.out.println("--- Task Executed at " + LocalDateTime.now());
        // اینجا لاجیک اصلی بیزینس شما قرار میگیره

        // ثبت در تاریخچه
        logHistory("Task executed successfully", "SUCCESS");
    }

    // --- مدیریت تاریخچه ---

    public List<ExecutionHistory> getHistory() {
        // برگرداندن کپی لیست برای جلوگیری از خطای همزمانی
        return new ArrayList<>(historyList);
    }

    private void logHistory(String message, String status) {
        ExecutionHistory history = new ExecutionHistory();
        history.setMessage(message);
        history.setStatus(status);
        history.setExecutionTime(LocalDateTime.now());

        // نگه داشتن فقط ۱۰ رکورد آخر (برای جلوگیری از پر شدن حافظه)
        if (historyList.size() >= 10) {
            historyList.remove(0);
        }
        historyList.add(history);
    }
}
