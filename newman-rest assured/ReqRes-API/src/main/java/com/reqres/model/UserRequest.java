package com.reqres.model;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class UserRequest {
    private String name;
    private String job;
    private String email;
    private String password;

    public static UserRequest fromMap(Map<String, String> data) {
        return UserRequest.builder()
                .name(data.getOrDefault("name", null))
                .job(data.getOrDefault("job", null))
                .email(data.getOrDefault("email", null))
                .password(data.getOrDefault("password", null))
                .build();
    }
}