package com.mizeTech.resourceChain.storage;

import com.mizeTech.resourceChain.Storage;
import com.mizeTech.resourceChain.model.ExchangeRateList;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;

/**
 * File system storage that saves exchange rates as simple JSON text files.
 */
public class FileSystemStorage implements Storage<ExchangeRateList> {

    private final Path filePath;
    private final Duration expiration;
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

    public FileSystemStorage(Path filePath, Duration expiration) {
        this.filePath = filePath;
        this.expiration = expiration;
    }

    @Override
    public ExchangeRateList read() {
        System.out.println("Reading Files");
        try {
            if (!Files.exists(filePath)) {
                return null;
            }

            byte[] bytes = Files.readAllBytes(filePath);
            return mapper.readValue(bytes, ExchangeRateList.class);

        } catch (IOException e) {
            throw new RuntimeException("Failed to read from file storage", e);
        }
    }

    @Override
    public void write(ExchangeRateList value) {
        try {
            byte[] bytes = mapper.writeValueAsBytes(value);
            Files.write(filePath, bytes);
        } catch (IOException e) {
        System.out.println(e);
            throw new RuntimeException("Failed to write to file storage", e);
        }
    }

    @Override
    public boolean isExpired() {
        try {
            if (!Files.exists(filePath)) {
                return true;
            }

            Instant lastModified = Files.getLastModifiedTime(filePath).toInstant();
            return Instant.now().isAfter(lastModified.plus(expiration));

        } catch (IOException e) {
            throw new RuntimeException("Failed to check expiration", e);
        }
    }
}