package com.reqres.api;

import com.reqres.model.ColorUpdateRequest;
import com.reqres.utils.SpecBuilder;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ResourceApi {
    private static final String COLORS_ROUTE = "/api/colors";

    public static Response getColors() {
        return given(SpecBuilder.getRequestSpec())
                .when()
                .get(COLORS_ROUTE);
    }

    public static Response getSingleColor(int id) {
        return given(SpecBuilder.getRequestSpec())
                .when()
                .get(COLORS_ROUTE + "/" + id);
    }

    public static Response updateColor(int id, ColorUpdateRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .put(COLORS_ROUTE + "/" + id);
    }

    public static Response patchColor(int id, ColorUpdateRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .patch(COLORS_ROUTE + "/" + id);
    }

    public static Response deleteColor(int id) {
        return given(SpecBuilder.getRequestSpec())
                .when()
                .delete(COLORS_ROUTE + "/" + id);
    }
}