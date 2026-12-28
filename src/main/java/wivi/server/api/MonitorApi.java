package wivi.server.api;

import java.util.ArrayList;
import java.util.List;

public class MonitorApi {

    private static final String BASE_URL = "https://www.wienerlinien.at/ogd_realtime/monitor";

    public Response fetchMonitor(List<Integer> stopIds, List<String> activateTrafficInfo) {
        String url = buildUrl(stopIds, activateTrafficInfo);
        System.out.println(url);
        return null;
    }

    public Response fetchMonitor(int stopId) {
        return fetchMonitor(List.of(stopId), List.of());
    }

    private String buildUrl(List<Integer> stopIds, List<String> activateTrafficInfo) {
        if (stopIds == null || stopIds.isEmpty()) {
            throw new IllegalArgumentException("stopIds must not be empty");
        }

        List<String> apiParameters = new ArrayList<>();

        for (Integer stopId : stopIds) {
            apiParameters.add("stopId=" + stopId);
        }

        if (activateTrafficInfo != null) {
            for (String info : activateTrafficInfo) {
                apiParameters.add("activateTrafficInfo=" + info);
            }
        }

        return BASE_URL + "?" + String.join("&", apiParameters);
    }
}