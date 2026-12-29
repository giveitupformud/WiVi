package wivi.server.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MonitorScheduler {
    private final Runnable task;
    private final long intervalSeconds;
    private final ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);

    public MonitorScheduler(Runnable task, long intervalSeconds) {
        if(intervalSeconds <= 0){
            throw new IllegalArgumentException("intervalSeconds must be greater than 0");
        }
        this.task = task;
        this.intervalSeconds = intervalSeconds;
    }
    public void start() {
        executor.scheduleWithFixedDelay(task, 0, intervalSeconds, TimeUnit.SECONDS);
    }
    public void stop() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(15, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

