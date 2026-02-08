package com.reqres.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class UserManagementDataReader {

    private static Map<String, Object> data;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            data = mapper.readValue(new File("src/test/resources/user-management-data.json"), Map.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load user management test data", e);
        }
    }

    public static int getValidPage() {
        return (int) data.get("validPage");
    }

    public static int getInvalidPage() {
        return (int) data.get("invalidPage");
    }

    public static int getValidUserId() {
        return (int) data.get("validUserId");
    }

    public static int getNonExistentUserId() {
        return (int) data.get("nonExistentUserId");
    }

    public static Map<String, String> getUpdateUserPayload() {
        return (Map<String, String>) data.get("updateUserPayload");
    }
}