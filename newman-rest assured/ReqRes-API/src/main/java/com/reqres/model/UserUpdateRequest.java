package com.reqres.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class UserUpdateRequest {
    private DataSection data;
    private SupportSection support;
    private MetaSection _meta;

    @Data
    @Builder
    public static class DataSection {
        private Integer id;
        private String email;
        private String first_name;
        private String last_name;
        private String avatar;
    }

    @Data
    @Builder
    public static class SupportSection {
        private String url;
        private String text;
    }

    @Data
    @Builder
    public static class MetaSection {
        private String powered_by;
        private String upgrade_url;
        private String docs_url;
        private String template_gallery;
        private String message;
        private List<String> features;
        private String upgrade_cta;
    }

    public static UserUpdateRequest createCompletePayload(int userId) {
        return UserUpdateRequest.builder()
                .data(DataSection.builder()
                        .id(userId)
                        .email("roberdaniel@reqres.in")
                        .first_name("Rober")
                        .last_name("Sameh")
                        .avatar("https://reqres.in/img/faces/5-image.jpg")
                        .build())
                .support(SupportSection.builder()
                        .url("https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral")
                        .text("Tired of writing endless social media content? Let Content Caddy generate it for you.")
                        .build())
                ._meta(MetaSection.builder()
                        .powered_by("🚀 ReqRes - Deploy backends in 30 seconds")
                        .upgrade_url("https://app.reqres.in/upgrade")
                        .docs_url("https://reqres.in")
                        .template_gallery("https://app.reqres.in/templates")
                        .message("This API is powered by ReqRes. Deploy your own backend in 30 seconds!")
                        .features(List.of(
                                "30 Second Backend Templates",
                                "Custom API Endpoints",
                                "Data Persistence",
                                "Real-time Analytics"
                        ))
                        .upgrade_cta("Upgrade to Pro for unlimited requests, custom endpoints, and data persistence")
                        .build())
                .build();
    }

    public static UserUpdateRequest createPartialPayload(Map<String, String> partialData) {
        return UserUpdateRequest.builder()
                .data(DataSection.builder()
                        .email(partialData.getOrDefault("email", null))
                        .first_name(partialData.getOrDefault("first_name", null))
                        .last_name(partialData.getOrDefault("last_name", null))
                        .avatar(partialData.getOrDefault("avatar", null))
                        .build())
                .build();
    }
}