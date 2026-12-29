package wivi.server.api;

import java.util.List;

public class MonitorTask implements Runnable{
    private final MonitorApi monitor;
    private final List<Integer> stopIds;

    //prevents race condition
    private volatile Response response;

    public MonitorTask(MonitorApi monitor, List<Integer> stopIds) {
        this.monitor = monitor;
        this.stopIds = List.copyOf(stopIds);
    }

    public Response getLatestResponse() {
        return response;
    }

    @Override
    public void run() {
        try {
            this.response = monitor.fetchMonitor(this.stopIds, List.of());
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
