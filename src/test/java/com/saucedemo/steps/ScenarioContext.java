package com.saucedemo.steps; // Or your common utility package

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {
    private Map<String, Object> contextData;

    public ScenarioContext() { // <-- This is the required public zero-argument constructor
        contextData = new HashMap<>();
    }

    public void set(String key, Object value) {
        contextData.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) contextData.get(key);
    }

    public boolean containsKey(String key) {
        return contextData.containsKey(key);
    }
}