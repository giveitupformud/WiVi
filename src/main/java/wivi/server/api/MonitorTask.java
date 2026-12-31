package wivi.server.api;

import java.util.List;

/**
 * Fetches monitor data for a fixed set of stops and keeps the latest result.
 * Safe to read from other threads while the task is running
 */
public class MonitorTask implements Runnable{
    private final MonitorApi monitor;
    private final List<Integer> stopIds;

    // volatile: written by the polling thread, read by others
    private volatile Response response;

    /**
     *
     * @param monitor API Client used for the requests
     * @param stopIds stops to query; the list is copied later changes have no effect
     *
     */
    public MonitorTask(MonitorApi monitor, List<Integer> stopIds) {
        this.monitor = monitor;
        this.stopIds = List.copyOf(stopIds);
    }

    /**
     * Returns the result of the last successful request without calling the API.
     *
     * @return the latest response, or null if no request has succeeded yet
     */
    public Response getLatestResponse() {
        return response;
    }

    /**
     * Performs one request. On failure the error is logged
     * and the previous response is kept.
     */
    @Override
    public void run() {
        try {
            this.response = monitor.fetchMonitor(this.stopIds, List.of());

        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
