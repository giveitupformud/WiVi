package wivi.server.api;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        MonitorApi api = new MonitorApi();

        try {
            Response response = api.fetchMonitor(147);
            response.data().monitors().forEach(m ->
                    System.out.println(m.locationStop().properties().title()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}