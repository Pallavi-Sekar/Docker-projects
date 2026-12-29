import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class WeatherServer {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(8))
            .build();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", 3000), 0);
        server.createContext("/api/weather", WeatherServer::handleWeather);
        server.start();
        System.out.println("Backend running on port 3000");
    }

    private static void handleWeather(HttpExchange exchange) throws IOException {
        if (!"GET".equals(exchange.getRequestMethod())) {
            send(exchange, 405, "{\"error\":\"Use GET\"}");
            return;
        }

        String city = queryParam(exchange.getRequestURI().getRawQuery(), "city");
        if (city == null || city.isBlank()) {
            send(exchange, 400, "{\"error\":\"Please provide a city name\"}");
            return;
        }

        try {
            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
                    + URLEncoder.encode(city, StandardCharsets.UTF_8)
                    + "&count=1";
            String geoJson = get(geoUrl);

            if (!geoJson.contains("\"results\"")) {
                send(exchange, 404, "{\"error\":\"City not found\"}");
                return;
            }

            String name = quotedField(geoJson, "name");
            String country = quotedField(geoJson, "country");
            double latitude = numberField(geoJson, "latitude");
            double longitude = numberField(geoJson, "longitude");

            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                    + "&longitude=" + longitude
                    + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m";
            String weatherJson = get(weatherUrl);
            String current = weatherJson.substring(weatherJson.indexOf("\"current\""));

            String json = "{"
                    + "\"city\":\"" + escape(name) + "\","
                    + "\"country\":\"" + escape(country) + "\","
                    + "\"temperature\":" + numberField(current, "temperature_2m") + ","
                    + "\"feelsLike\":" + numberField(current, "apparent_temperature") + ","
                    + "\"humidity\":" + (int) numberField(current, "relative_humidity_2m") + ","
                    + "\"windSpeed\":" + numberField(current, "wind_speed_10m") + ","
                    + "\"weatherCode\":" + (int) numberField(current, "weather_code")
                    + "}";
            send(exchange, 200, json);
        } catch (Exception e) {
            send(exchange, 500, "{\"error\":\"Unable to fetch weather\"}");
        }
    }

    private static String get(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(12))
                .GET()
                .build();
        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("Upstream request failed");
        }
        return response.body();
    }

    private static String queryParam(String rawQuery, String key) {
        if (rawQuery == null || rawQuery.isBlank()) {
            return null;
        }
        for (String pair : rawQuery.split("&")) {
            String[] parts = pair.split("=", 2);
            String name = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            if (key.equals(name)) {
                return parts.length > 1 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "";
            }
        }
        return null;
    }

    private static String quotedField(String json, String key) {
        String marker = "\"" + key + "\":\"";
        int start = json.indexOf(marker);
        if (start < 0) {
            return "";
        }
        start += marker.length();
        int end = json.indexOf('"', start);
        return end < 0 ? "" : json.substring(start, end);
    }

    private static double numberField(String json, String key) {
        String marker = "\"" + key + "\":";
        int start = json.indexOf(marker);
        if (start < 0) {
            throw new IllegalArgumentException("Missing field: " + key);
        }
        start += marker.length();
        int end = start;
        while (end < json.length()) {
            char c = json.charAt(end);
            if ((c >= '0' && c <= '9') || c == '-' || c == '.' || c == '+') {
                end++;
            } else {
                break;
            }
        }
        return Double.parseDouble(json.substring(start, end));
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static void send(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
