package com.mizeTech.resourceChain;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages a chain of storages and provides logic for retrieving values.
 * If the value is found in a lower-priority storage, it gets propagated upward.
 */
public class ChainResource<T> {
    private final List<Storage<T>> chain;

    public ChainResource(List<Storage<T>> chain) {
        if (chain == null || chain.isEmpty()) {
            throw new IllegalArgumentException("Storage chain must not be empty");
        }
        this.chain = new ArrayList<>(chain); // Defensive copy
    }

    public T getValue() {
        T value = null;
        int foundIndex = -1;

        // Try to find a non-expired value in the chain
        for (int i = 0; i < chain.size(); i++) {
            Storage<T> storage = chain.get(i);
            T candidate = storage.read();
            if (candidate == null) continue;
            if (!storage.isExpired()) {
                value = candidate;
                foundIndex = i;
                break;
            }
        }

        // If no valid value is found, fallback to WebService
        if (value == null) {
            Storage<T> last = chain.get(chain.size() - 1);
            value = last.read();
            foundIndex = chain.size() - 1;
        }

        // Propagate the value upward through writable storages
        for (int j = foundIndex - 1; j >= 0; j--) {
            try {
                chain.get(j).write(value);
            } catch (UnsupportedOperationException ignored) {
                // Skip read-only storages
            }
        }

        return value;
    }
}