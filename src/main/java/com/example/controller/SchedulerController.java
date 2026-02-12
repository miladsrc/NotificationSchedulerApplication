package com.example.controller;

import com.example.service.SchedulerService;
import com.example.model.ExecutionHistory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/scheduler")
@CrossOrigin(origins = "*")
public class SchedulerController {

    private final SchedulerService schedulerService;

    public SchedulerController(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        // فرض بر این است که متد getStatus در سرویس شما وجود دارد
        // اگر نیست، باید آن را در SchedulerService اضافه کنید
        return ResponseEntity.ok(Map.of(
                "enabled", schedulerService.isSchedulerEnabled(),
                "fixedRate", 5000, // مقدار واقعی را از کانفیگ بگیرید
                "cronExpression", "-"
        ));
    }

    @PostMapping("/toggle")
    public ResponseEntity<Map<String, Object>> toggleScheduler(
            @RequestBody Map<String, Boolean> payload) {
        boolean enable = payload.get("enabled");
        if (enable) {
            schedulerService.startScheduler();
        } else {
            schedulerService.stopScheduler();
        }
        return ResponseEntity.ok(Map.of("success", true, "message", enable ? "زمان‌بند فعال شد" : "زمان‌بند متوقف شد"));
    }

    @PostMapping("/trigger")
    public ResponseEntity<Map<String, Object>> manualTrigger() {
        schedulerService.executeTask(); // اجرای دستی
        return ResponseEntity.ok(Map.of("success", true, "message", "تسک با موفقیت اجرا شد"));
    }

    @GetMapping("/history")
    public ResponseEntity<List<ExecutionHistory>> getHistory() {
        return ResponseEntity.ok(schedulerService.getHistory());
    }
}
