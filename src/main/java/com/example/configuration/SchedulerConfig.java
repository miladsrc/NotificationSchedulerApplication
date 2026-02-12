package com.example.configuration;

import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

/**
 * Configuration class for customizing the scheduler's behavior
 *
 * This configuration provides:
 * - Custom thread pool for scheduled tasks
 * - Proper naming for easier debugging
 * - Graceful shutdown handling
 */
@Log4j2
@Configuration
public class SchedulerConfig implements SchedulingConfigurer {

    /**
     * Configure the task scheduler with a custom thread pool
     *
     * Benefits:
     * - Prevents blocking of other scheduled tasks
     * - Allows concurrent execution if needed
     * - Provides better resource management
     */
    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();

        // Set pool size (adjust based on number of scheduled tasks)
        taskScheduler.setPoolSize(5);

        // Set thread name prefix for easier log tracking
        taskScheduler.setThreadNamePrefix("scheduled-task-");

        // Wait for tasks to complete on shutdown
        taskScheduler.setWaitForTasksToCompleteOnShutdown(true);

        // Set await termination timeout (30 seconds)
        taskScheduler.setAwaitTerminationSeconds(30);

        // Initialize the scheduler
        taskScheduler.initialize();

        taskRegistrar.setTaskScheduler(taskScheduler);

        log.info("Custom task scheduler configured successfully with pool size: {}",
                 taskScheduler.getPoolSize());
    }
}
