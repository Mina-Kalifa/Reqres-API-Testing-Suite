package com.reqres.utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {
        Map<String, String> headers = JsonDataReader.getHeaders();
        return new RequestSpecBuilder()
                .setBaseUri(JsonDataReader.getBaseUrl())
                .setContentType(ContentType.JSON)
                .addHeaders(headers)
                .build();
    }
}