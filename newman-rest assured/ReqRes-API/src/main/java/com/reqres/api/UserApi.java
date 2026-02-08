package com.reqres.api;

import com.reqres.model.UserRequest;
import com.reqres.model.UserUpdateRequest;
import com.reqres.utils.SpecBuilder;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String USERS_ROUTE = "/api/users";

    // Handles: "get users" & "verify prevent get users with invalid page number"
    public static Response getUsers(int page) {
        return given(SpecBuilder.getRequestSpec())
                .queryParam("page", page)
                .when()
                .get(USERS_ROUTE);
    }

    // Handles: "get specific user using id" & "verify prevent get specific user not exist"
    public static Response getSingleUser(Object id) {
        return given(SpecBuilder.getRequestSpec())
                .when()
                .get(USERS_ROUTE + "/" + id);
    }

    // Handles: "update complete specific user"
    public static Response updateUser(Object id, UserUpdateRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .put(USERS_ROUTE + "/" + id);
    }

    // Handles: "update partial specific user"
    public static Response patchUser(Object id, UserUpdateRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .patch(USERS_ROUTE + "/" + id);
    }

    // Handles: "delete specific user"
    public static Response deleteUser(Object id) {
        return given(SpecBuilder.getRequestSpec())
                .when()
                .delete(USERS_ROUTE + "/" + id);
    }

    // Handles: "register user"
    public static Response registerUser(UserRequest payload) {
        return given(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post(USERS_ROUTE);
    }
}