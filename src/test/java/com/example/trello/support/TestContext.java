package com.example.trello.support;

import java.util.HashMap;
import java.util.Map;

public class TestContext {
    private final Map<String, Object> store = new HashMap<>();

    public void put(String key, Object value) {
        store.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) store.get(key);
    }

    public boolean has(String key) {
        return store.containsKey(key);
    }
}
