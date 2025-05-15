package com.saucedemo.configReader;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saucedemo.utils.PathUtil;

import java.io.File;
import java.io.IOException;

public class JsonReader {

    private static JsonNode jsonNode;

    static {
        try {
            String jsonFilePath = PathUtil.getTestDataJsonFilePath("testData.json"); // Default path, can
            // be changed
            File jsonFile = new File(jsonFilePath);
            if (jsonFile.exists()) {
                ObjectMapper objectMapper = new ObjectMapper();
                jsonNode = objectMapper.readTree(jsonFile);
            } else {
                System.err.println("JSON file not found: " + jsonFilePath);
                jsonNode = new ObjectMapper().createObjectNode();
            }

        } catch (IOException e) {
            System.err.println("Error reading JSON file: ");
            e.printStackTrace();
            jsonNode = new ObjectMapper().createObjectNode();
        }
    }

    public static String getJsonValue(String key) {
        if (jsonNode.has(key)) {
            return jsonNode.get(key).asText();
        } else {
            System.err.println("Key not found in JSON: " + key);
            return null;
        }
    }

    public static JsonNode getJsonNode(String key) {
        if (jsonNode.has(key)) {
            return jsonNode.get(key);
        } else {
            System.err.println("Key not found in JSON: " + key);
            return null;
        }
    }

    public static JsonNode getRootJsonNode() {
        return jsonNode;
    }

    public static JsonNode getNestedJsonNode(String... keys) {
        JsonNode currentNode = jsonNode;
        for (String key : keys) {
            if (currentNode.has(key)) {
                currentNode = currentNode.get(key);
            } else {
                System.err.println("Nested key not found in JSON: " + key);
                return null;
            }
        }
        return currentNode;
    }
}
