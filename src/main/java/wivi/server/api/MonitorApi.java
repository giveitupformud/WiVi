package wivi.server.api;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;


/**
 * Client for the Monitor endpoint of the Wiener Linien real-time API.
 */
public class MonitorApi {

    private static final String BASE_URL = "https://www.wienerlinien.at/ogd_realtime/monitor";
    private static final int TIMEOUT_MS = 5000;

    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    /**
     * Fetches real-time data for one or more stops in a single request.
     * @param stopIds             Stops to query, must not be empty
     * @param activateTrafficInfo traffic into types, e.g "stoerungkurz";
     *                            may be empty
     * @return returns parsed API response
     * @throws IOException if the request fauls or the status is not 200
     * @throws IllegalArgumentException if stopIds is null or empty
     */
    public Response fetchMonitor(List<Integer> stopIds, List<String> activateTrafficInfo) throws IOException {
        return request(buildUrl(stopIds, activateTrafficInfo));
    }

/**
 * Fetches real-time data for one or more stops in a single request.
 *
 * @param stopId stop to query
 * @return the parse API response
 * @throws IOException fi the request fials or status is not 200
 * */
    public Response fetchMonitor(int stopId) throws IOException {
        return fetchMonitor(List.of(stopId), List.of());
    }

    private Response request(String url) throws IOException {
        HttpURLConnection con = (HttpURLConnection) URI.create(url).toURL().openConnection();

        try {
            con.setRequestMethod("GET");
            con.setConnectTimeout(TIMEOUT_MS);
            con.setReadTimeout(TIMEOUT_MS);

            int responseCode = con.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("HTTP response code: " + responseCode);
            }

            try (InputStream in = con.getInputStream()) {
                return mapper.readValue(in, Response.class);
            }
        } finally {
            con.disconnect();
        }
    }

    /**
     * Builds the request URL. Each value is added as its own query parameter,
     * because the API expects the parameter name to be repeated.
     *
     * @param stopIds             stops to query, must not be empty
     * @param activateTrafficInfo traffic info types, may be null or empty
     * @return the complete URL
     * @throws IllegalArgumentException if stopIds is null or empty
     */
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