package com.ridsys.rsms.THREAD;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class AsyncConfig {
//	@Bean("bulkActivationExecutor")
//    public TaskExecutor bulkActivationExecutor() {
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        executor.setCorePoolSize(3);        // Minimum number of threads to keep alive
//        executor.setMaxPoolSize(10);        // Maximum allowed concurrent threads
//        executor.setQueueCapacity(100);     // Tasks to queue before scaling threads
//        executor.setThreadNamePrefix("BulkAct-");
//        executor.initialize();
//        return executor;
//    }
	@Bean(name = "bulkActivationExecutor")
    public TaskExecutor bulkActivationExecutor() {
        return buildExecutor("BulkAct-", 3, 10, 100);
    }

    @Bean(name = "bulkDeactivationExecutor")
    public TaskExecutor bulkDeactivationExecutor() {
        return buildExecutor("BulkDeact-", 3, 10, 100);
    }

    @Bean(name = "bulkSmartcardRefreshExecutor") 
    public TaskExecutor bulkSmartcardRefreshExecutor() {
        return buildExecutor("BulkSmartRefresh-", 3, 10, 100);
    }

    private ThreadPoolTaskExecutor buildExecutor(String prefix, int corePoolSize, int maxPoolSize, int queueCapacity) {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setThreadNamePrefix(prefix);
        executor.setCorePoolSize(corePoolSize);//minium number of threads to keep alive
        executor.setMaxPoolSize(maxPoolSize);//maximuk allowed concurrent thread
        executor.setQueueCapacity(queueCapacity);
        executor.setWaitForTasksToCompleteOnShutdown(true); // Optional: wait for threads on app shutdown
        executor.setAwaitTerminationSeconds(30);            // Optional: wait time before force shutdown
        executor.initialize();
        return executor;
    }
    
    
    
}
