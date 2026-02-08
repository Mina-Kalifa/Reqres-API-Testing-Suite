package com.reqres.api;

import com.reqres.model.UserRequest;
import com.reqres.utils.SpecBuilder;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthApi {
    private static final String REGISTER_ROUTE = "/api/register";
    private static final String LOGIN_ROUTE = "/api/login";
    private static final String LOGOUT_ROUTE = "/api/logout";

    public static Response register(UserRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post(REGISTER_ROUTE);
    }

    public static Response login(UserRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post(LOGIN_ROUTE);
    }

    public static Response logout() {
        return given(SpecBuilder.getRequestSpec())
                .body("{}")
                .when()
                .post(LOGOUT_ROUTE);
    }
}