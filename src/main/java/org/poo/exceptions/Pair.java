package org.poo.exceptions;

import lombok.Data;

@Data
public final class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
}
