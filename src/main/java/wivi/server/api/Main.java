package wivi.server.api;

import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        MonitorApi api = new MonitorApi();
        MonitorTask task = new MonitorTask(api, List.of(147, 148));

        //for test prints
        Runnable fetchAndPrint = () -> {
            task.run();
            print(task.getLatestResponse());
        };
        //5s is the sweetspot for the api
        MonitorScheduler scheduler = new MonitorScheduler(fetchAndPrint, 5);
        scheduler.start();

        Thread.sleep(10_000);
        scheduler.stop();
        System.out.println("Stopped");
    }

    private static void print(Response response) {
        if (response == null) {
            System.out.println("No data available");
            return;
        }
        response.data().monitors().forEach(m ->
                System.out.println(m.locationStop().properties().title()));
    }
}