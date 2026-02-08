package com.reqres.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonDataReader {

    private static Map<String, Object> data;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            data = mapper.readValue(new File("src/test/resources/test-data.json"), Map.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data from JSON file", e);
        }
    }

    public static String getBaseUrl() {
        return (String) data.get("baseUrl");
    }

    public static Map<String, String> getHeaders() {
        return (Map<String, String>) data.get("headers");
    }

    public static Map<String, String> getUser(int index) {
        return (Map<String, String>) ((java.util.List<?>) data.get("users")).get(index);
    }
}