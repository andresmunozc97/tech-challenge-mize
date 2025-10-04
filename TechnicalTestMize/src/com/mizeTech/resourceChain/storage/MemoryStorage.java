package com.mizeTech.resourceChain.storage;

import com.mizeTech.resourceChain.Storage;
import com.mizeTech.resourceChain.model.ExchangeRateList;
import java.time.Duration;
import java.time.Instant;

/**
 * In-memory storage.
 * Fast, volatile, and supports expiration time.
 */
public class MemoryStorage implements Storage<ExchangeRateList> {
    private ExchangeRateList value;
    private Instant loadedAt;
    private final Duration ttl;

    public MemoryStorage(Duration ttl) {
        this.ttl = ttl;
    }

    @Override
    public synchronized ExchangeRateList read() {
        System.out.println("Reading Memory");
        return value;
    }

    @Override
    public synchronized void write(ExchangeRateList value) {
        this.value = value;
        this.loadedAt = Instant.now();
    }

    @Override
    public synchronized boolean isExpired() {
        return value == null || loadedAt == null || Instant.now().isAfter(loadedAt.plus(ttl));
    }
}