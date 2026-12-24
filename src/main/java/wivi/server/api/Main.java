
package wivi.server.api;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;

public class Main {
    public static void main(String[] args) {
        String address = "https://www.wienerlinien.at/ogd_realtime/monitor?stopId=147";
        HttpURLConnection con = null;

        try {
            con = (HttpURLConnection) URI.create(address).toURL().openConnection();
            con.setRequestMethod("GET");

            int responseCode = con.getResponseCode();
            if (responseCode != 200) {
                throw new RuntimeException("HttpResponseCode: " + responseCode);
            }

            ObjectMapper mapper = new ObjectMapper()
                    .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            try (InputStream in = con.getInputStream()) {
                Response response = mapper.readValue(in, Response.class);

                response.data().monitors().forEach(m ->
                        System.out.println(m.locationStop().properties().title()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }
    }
}