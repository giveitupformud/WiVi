package wivi.server.api;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        MonitorApi api = new MonitorApi();
        MonitorTask task = new MonitorTask(api, List.of(147,148));
        MonitorScheduler scheduler = new MonitorScheduler(task,15);
        scheduler.start();
        Thread.sleep(5_000);

        Response response = task.getLatestResponse();
        if (response != null) {
            response.data().monitors().forEach(m ->
                    System.out.println(m.locationStop().properties().title()));
        } else {
            System.out.println("No data available");
        }
        scheduler.stop();
        System.out.println("Stopped");

    }
}