package wivi.server.api;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MonitorApi api = new MonitorApi();
        List<Integer> stopIds = List.of(147, 148);
        MonitorTask task = new MonitorTask(api, stopIds);

        task.run();
        Response response = task.getLatestResponse();

        if (response != null) {
            response.data().monitors().forEach(m ->
                    System.out.println(m.locationStop().properties().title()));
        } else {
            System.out.println("No data available");
        }
    }
}