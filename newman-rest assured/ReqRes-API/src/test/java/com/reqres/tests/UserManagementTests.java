package com.reqres.tests;

import com.reqres.api.UserApi;
import com.reqres.model.UserRequest;
import com.reqres.model.UserUpdateRequest;
import com.reqres.utils.UserManagementDataReader;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.util.Map;

public class UserManagementTests {

    @Test(description = "Get Users - Validate Pages and Data Types")
    public void testGetUsers() {
        int validPage = UserManagementDataReader.getValidPage();
        Response response = UserApi.getUsers(validPage);

        validateStatusCode(response, 200);
        validateUserListResponse(response);
    }

    @Test(description = "Verify prevent get users with invalid page number")
    public void testGetUsersInvalidPage() {
        int invalidPage = UserManagementDataReader.getInvalidPage();
        Response response = UserApi.getUsers(invalidPage);

        validateStatusCode(response, 400, 404);
    }

    @Test(description = "Get Specific User")
    public void testGetSingleUser() {
        int validUserId = UserManagementDataReader.getValidUserId();
        Response response = UserApi.getSingleUser(validUserId);

        validateStatusCode(response, 200);
        validateSingleUserResponse(response, validUserId);
    }

    @Test(description = "Get User Not Found")
    public void testGetUserNotFound() {
        int nonExistentUserId = UserManagementDataReader.getNonExistentUserId();
        Response response = UserApi.getSingleUser(nonExistentUserId);

        validateStatusCode(response, 404);
    }

    @Test(description = "Update Complete Specific User (PUT)")
    public void testUpdateUser() {
        int validUserId = UserManagementDataReader.getValidUserId();
        UserUpdateRequest payload = UserUpdateRequest.createCompletePayload(validUserId);
        Response response = UserApi.updateUser(validUserId, payload);

        validateStatusCode(response, 200);
        validateUpdatedAt(response);
    }

    @Test(description = "Update Partial Specific User (PATCH)")
    public void testPatchUser() {
        int validUserId = UserManagementDataReader.getValidUserId();
        Map<String, String> partialData = UserManagementDataReader.getUpdateUserPayload();
        UserUpdateRequest payload = UserUpdateRequest.createPartialPayload(partialData);
        Response response = UserApi.patchUser(validUserId, payload);

        validateStatusCode(response, 200);
        validateUpdatedAt(response);
    }

    @Test(description = "Verify prevent update complete specific user with missing required information")
    public void testPreventUpdateUserWithMissingRequiredInfo() {
        int validUserId = UserManagementDataReader.getValidUserId();
        UserUpdateRequest payload = UserUpdateRequest.builder()
                .data(UserUpdateRequest.DataSection.builder()
                        .email(null) // Missing required email field
                        .first_name("Rober")
                        .last_name("Sameh")
                        .avatar("https://reqres.in/img/faces/5-image.jpg")
                        .build())
                .build();

        Response response = UserApi.updateUser(validUserId, payload);

        validateStatusCode(response, 400);
        validateErrorMessage(response, "Missing required field: email");
    }

    @Test(description = "Verify prevent update partial specific user with empty body")
    public void testPreventPatchUserWithEmptyBody() {
        int validUserId = UserManagementDataReader.getValidUserId();
        UserUpdateRequest emptyPayload = UserUpdateRequest.builder().build();

        Response response = UserApi.patchUser(validUserId, emptyPayload);

        validateStatusCode(response, 400);
        validateErrorMessage(response, "Request body cannot be empty");
    }



    @Test(description = "Delete Specific User")
    public void testDeleteUser() {
        int validUserId = UserManagementDataReader.getValidUserId();
        Response response = UserApi.deleteUser(validUserId);

        validateStatusCode(response, 204);
        validateEmptyResponseBody(response);
    }

    // Utility Methods
    private void validateStatusCode(Response response, int... expectedStatusCodes) {
        SoftAssert softAssert = new SoftAssert();
        boolean isValid = false;
        for (int code : expectedStatusCodes) {
            if (response.statusCode() == code) {
                isValid = true;
                break;
            }
        }
        softAssert.assertTrue(isValid, "Expected status codes: " + expectedStatusCodes + " but got " + response.statusCode());
        softAssert.assertAll();
    }

    private void validateUserListResponse(Response response) {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(response.jsonPath().getInt("page") > 0, "Page number is invalid");
        softAssert.assertTrue(response.jsonPath().getInt("per_page") > 0, "Per page value is invalid");
        softAssert.assertTrue(response.jsonPath().getInt("total") > 0, "Total value is invalid");

        List<Map<String, Object>> data = response.jsonPath().getList("data");
        softAssert.assertFalse(data.isEmpty(), "User data is empty");

        for (Map<String, Object> user : data) {
            softAssert.assertNotNull(user.get("id"), "User ID is null");
            softAssert.assertNotNull(user.get("email"), "User email is null");
            softAssert.assertNotNull(user.get("first_name"), "User first name is null");
            softAssert.assertNotNull(user.get("last_name"), "User last name is null");
            softAssert.assertNotNull(user.get("avatar"), "User avatar is null");
        }
        softAssert.assertAll();
    }

    private void validateSingleUserResponse(Response response, int expectedUserId) {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.jsonPath().getInt("data.id"), expectedUserId, "User ID mismatch");
        softAssert.assertTrue(response.jsonPath().getString("data.email").contains("@reqres.in"), "Invalid email format");
        softAssert.assertAll();
    }

    private void validateUpdatedAt(Response response) {
        SoftAssert softAssert = new SoftAssert();
        String updatedAt = response.jsonPath().getString("updatedAt");
        softAssert.assertTrue(updatedAt.matches("\\d{4}-\\d{2}-\\d{2}T.+"), "Invalid Date Format");
        softAssert.assertAll();
    }

    private void validateEmptyResponseBody(Response response) {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(response.getBody().asString().isEmpty(), "Response body is not empty");
        softAssert.assertAll();
    }

    // Utility Method for Error Message Validation
    private void validateErrorMessage(Response response, String expectedMessage) {
        SoftAssert softAssert = new SoftAssert();
        String actualMessage = response.jsonPath().getString("error");
        softAssert.assertEquals(actualMessage, expectedMessage, "Error message mismatch");
        softAssert.assertAll();
    }
}