package com.mizeTech.resourceChain.storage;

import com.mizeTech.resourceChain.Storage;
import com.mizeTech.resourceChain.model.ExchangeRateList;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

/**
 * Read-only storage that fetches exchange rates from the web API
 */
public class WebServiceStorage implements Storage<ExchangeRateList> {

    private final String appId;
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

    public WebServiceStorage(String appId) {
        this.appId = appId;
    }

    @Override
    public ExchangeRateList read() {
        System.out.println("Reading Web");
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://openexchangerates.org/api/latest.json?app_id=" + appId))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed to fetch from API: " + response.statusCode());
            }

            String body = response.body();

            // Parse JSON using Jackson
            JsonNode root = mapper.readTree(body);
            long timestamp = root.get("timestamp").asLong();
            JsonNode ratesNode = root.get("rates");

            Map<String, Double> rates = new HashMap<>();
            Iterator<Map.Entry<String, JsonNode>> fields = ratesNode.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                rates.put(entry.getKey(), entry.getValue().asDouble());
            }

            ExchangeRateList list = new ExchangeRateList();
            list.setTimestamp(Instant.ofEpochSecond(timestamp));
            list.setRates(rates);

            return list;

        } catch (Exception e) {
            throw new RuntimeException("Error fetching exchange rates", e);
        }
    }

    @Override
    public void write(ExchangeRateList value) {
        throw new UnsupportedOperationException("WebService is read-only");
    }

    @Override
    public boolean isExpired() {
        // This is live data; expiration isn't checked here.
        return false;
    }
}