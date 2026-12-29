package wivi.server.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Runs a task repeatedly in its own thread.
 * A stopped scheduler connot be started again
 */
public class MonitorScheduler {
    private final Runnable task;
    private final long intervalSeconds;
    private final ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);

    /**
     *
     * @param task            task to run; must handle its own exeption
     *                        ozherwise no further runs take place
     * @param intervalSeconds  pause between two runs in seconds
     * @throws IllegalArgumentException if intervalSeconds is <= 0
     *
     */
    public MonitorScheduler(Runnable task, long intervalSeconds) {
        if(intervalSeconds <= 0){
            throw new IllegalArgumentException("intervalSeconds must be greater than 0");
        }
        this.task = task;
        this.intervalSeconds = intervalSeconds;
    }

    /**
     * Starts the first run imediately and returns without waiting for it
     * Must be called only once
     */
    public void start() {
        executor.scheduleWithFixedDelay(task, 0, intervalSeconds, TimeUnit.SECONDS);
    }

    /**
     * Prevents further runs and waits up to 15 seconds for a running one,
     * then interrupts it
     */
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

