package com.reqres.utils;

import com.reqres.model.ColorUpdateRequest;

import java.util.Map;

public class ResourceDataReader {

    public static int getValidColorId() {
        return 3;
    }

    public static int getInvalidColorId() {
        return 23;
    }

    public static Map<String, String> getSupportInfo() {
        return Map.of(
                "urlSubstring", "contentcaddy.io",
                "text", "Tired of writing endless social media content? Let Content Caddy generate it for you."
        );
    }

    public static ColorUpdateRequest getCompleteColorUpdatePayload() {
        return ColorUpdateRequest.builder()
                .name("Updated Color Name")
                .year("2024")
                .color("#123456")
                .pantoneValue("19-4052")
                .build();
    }

    public static ColorUpdateRequest getPartialColorUpdatePayload() {
        return ColorUpdateRequest.builder()
                .name("Partially Updated Color")
                .build();
    }
}