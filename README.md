## API Access (Server)

The server fetches real-time data from the Wiener Linien Open Government Data (OGD) API.
This is handled by the `MonitorApi` class in the `wivi.server.api` package.

### Usage

```java
MonitorApi api = new MonitorApi();

Response single = api.fetchMonitor(147);
Response multiple = api.fetchMonitor(List.of(147, 148), List.of("stoerungkurz"));
```

### Parameters

| Parameter | Required | Description |
|---|---|---|
| `stopIds` | yes | One or more stop IDs |
| `activateTrafficInfo` | no | Types of traffic information, e.g. `stoerungkurz` (short-term disruptions), `stoerunglang` (long-term disruptions), `aufzugsinfo` (elevator information) |

### Behavior

- Multiple stops are requested in a single API call.
- Connecting and reading each time out after 5 seconds.
- Network errors and HTTP status codes other than 200 throw an `IOException`.
- An empty `stopIds` list throws an `IllegalArgumentException`.
- The JSON response is mapped to the `Response` record using Jackson.

### Documentation

[Wiener Linien real-time data documentation (PDF, in German)](https://www.wienerlinien.at/ogd_realtime/doku/ogd/wienerlinien-echtzeitdaten-dokumentation.pdf)