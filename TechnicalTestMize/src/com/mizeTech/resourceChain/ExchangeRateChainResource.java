package com.mizeTech.resourceChain;

import com.mizeTech.resourceChain.model.ExchangeRateList;
import com.mizeTech.resourceChain.storage.FileSystemStorage;
import com.mizeTech.resourceChain.storage.MemoryStorage;
import com.mizeTech.resourceChain.storage.WebServiceStorage;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;

/**
 * Concrete ChainResource instance for ExchangeRateList.
 * Sets up the chain:
 * 1. MemoryStorage (read/write, expires after 1 hour)
 * 2. FileSystemStorage (read/write, expires after 4 hours)
 * 3. WebServiceStorage (read-only, live data)
 */
public class ExchangeRateChainResource extends ChainResource<ExchangeRateList> {

    public ExchangeRateChainResource(String appId, Path filePath, int memDuration, int fileDuration) {
        super(Arrays.asList(
            new MemoryStorage(Duration.ofHours(memDuration)),
            new FileSystemStorage(filePath, Duration.ofHours(fileDuration)),
            new WebServiceStorage(appId)
        ));
    }
}