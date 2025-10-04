package com.mizeTech.resourceChain;

/**
 * Generic interface for a storage unit in the chain.
 * Defines methods for reading, writing, and checking expiration.
 */

public interface Storage<T> {
    T read();                // Read the stored value
    void write(T value);     // Write the value (can throw exception if read-only)
    boolean isExpired();     // Whether the value is considered expired
}