package com.mizeTech;

import com.mizeTech.resourceChain.ExchangeRateChainResource;
import com.mizeTech.resourceChain.model.ExchangeRateList;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        // Read config file
        Config config = new Config("config.properties");

        String appId = config.get("api.key");
        String filePath = config.getOrDefault("file.path", "data/exchange_rates.json");

        int memDuration = Integer.parseInt(config.getOrDefault("memory.duration", "1"));
        int fileDuration = Integer.parseInt(config.getOrDefault("file.duration", "4"));

        // Initialize the ChainResource with storages
        ExchangeRateChainResource resource = new ExchangeRateChainResource(appId, Paths.get(filePath), memDuration, fileDuration);

        System.out.println("ExchangeRate Service Started.");
        System.out.println("Press [Enter] to fetch rates, or type 'exit' to quit.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine().trim();
                
                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting...");
                    break;
                }
                
                // Trigger fetching exchange rates
                try {
                    ExchangeRateList rates = resource.getValue();
                    System.out.println("Exchange Rates @ " + rates.getTimestamp());
                    rates.getRates().forEach((currency, rate) ->
                            System.out.printf("%s: %.2f%n", currency, rate)
                    );
                } catch (Exception e) {
                    System.out.println("Failed to fetch exchange rates: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }
}