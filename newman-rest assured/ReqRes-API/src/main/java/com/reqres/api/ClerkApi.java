package com.reqres.api;

import com.reqres.model.UserRequest;
import com.reqres.utils.SpecBuilder;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ClerkApi {
    private static final String CLERK_ROUTE = "/api/clerk/";

    // Handles: "link clerk user with clerk sub"
    public static Response linkPro(UserRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post(CLERK_ROUTE + "/link-pro");
    }

    // Handles: "auto-link clerk user with clerk sub"
    public static Response autoLinkPro() {
        return given(SpecBuilder.getRequestSpec())
                .body("{}")
                .when()
                .post(CLERK_ROUTE + "auto-link-pro");
    }

    // Handles: "unlink current user pro sub"
    public static Response unlinkPro() {
        return given(SpecBuilder.getRequestSpec())
                .body("{}")
                .when()
                .post(CLERK_ROUTE + "unlink-pro");
    }
}