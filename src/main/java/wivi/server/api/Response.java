package wivi.server.api;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@JsonIgnoreProperties(ignoreUnknown = true)
public record Response(
        DataType data,
        Message message) implements Serializable {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DataType(
            List<Monitor> monitors) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Monitor(
            LocationStop locationStop,
            List<Line> lines,
            Attributes2 attributes) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record LocationStop(
            String type,
            Geometry geometry,
            Properties properties) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Geometry(
            String type,
            List<Double> coordinates) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Properties(
            String name,
            String title,
            String municipality,
            int municipalityId,
            String type,
            String coordName,
            String gate,
            Attributes attributes) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Attributes(
            int rbl) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Line(
            String name,
            String towards,
            String direction,
            String platform,
            String richtungsId,
            boolean barrierFree,
            boolean realtimeSupported,
            boolean trafficjam,
            Departures departures,
            String type,
            int lineId) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Departures(
            List<Departure> departure) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Departure(
            DepartureTime departureTime,
            Vehicle vehicle) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DepartureTime(
            String timePlanned,
            String timeReal,
            int countdown) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Vehicle(
            String name,
            String towards,
            String direction,
            String platform,
            String richtungsId,
            boolean barrierFree,
            boolean cooling,
            boolean realtimeSupported,
            boolean trafficjam,
            String type,
            Attributes2 attributes,
            int linienId) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Attributes2(
    ) implements Serializable{
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Message(
            String value,
            int messageCode,
            String serverTime) implements Serializable{
    }
}

