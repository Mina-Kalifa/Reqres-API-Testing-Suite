package com.reqres.tests;

import com.reqres.api.AuthApi;
import com.reqres.model.UserRequest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.hamcrest.Matchers.*;

public class AuthenticationTests {

    @Test(description = "Register - Successful")
    public void testRegisterSuccess() {
        UserRequest payload = getValidUserRequest();
        Response response = AuthApi.register(payload);

        SoftAssert softAssert = new SoftAssert();
        validateStatusCode(response, 200, softAssert);
        validateToken(response, softAssert);
        validateResponseTime(response, 5000, softAssert);
        softAssert.assertAll();
    }

    @Test(description = "Verify prevent register with email already exist")
    public void testRegisterExistingEmail() {
        UserRequest payload = getValidUserRequest();
        Response response = AuthApi.register(payload);

        SoftAssert softAssert = new SoftAssert();
        if (response.statusCode() == 200) {
            softAssert.fail("BUG DETECTED: API returned 200 for existing user, expected 400");
        } else {
            validateStatusCode(response, 400, softAssert);
            validateErrorField(response, softAssert);
        }
        softAssert.assertAll();
    }

    @Test(description = "Login - Successful")
    public void testLoginSuccess() {
        UserRequest payload = getValidUserRequest();
        Response response = AuthApi.login(payload);

        SoftAssert softAssert = new SoftAssert();
        validateStatusCode(response, 200, softAssert);
        validateToken(response, softAssert);
        softAssert.assertAll();
    }

    @Test(description = "Login - Unsuccessful (Missing Password)")
    public void testLoginMissingPassword() {
        UserRequest payload = UserRequest.builder()
                .email("peter@klaven")
                .build();

        Response response = AuthApi.login(payload);

        SoftAssert softAssert = new SoftAssert();
        validateStatusCode(response, 400, softAssert);
        response.then().body("error", equalTo("Missing password"));
        softAssert.assertAll();
    }



    @Test(description = "Logout")
    public void testLogout() {
        Response response = AuthApi.logout();

        SoftAssert softAssert = new SoftAssert();
        validateStatusCode(response, 200, softAssert);
        softAssert.assertAll();
    }

    // Utility Methods
    private UserRequest getValidUserRequest() {
        return UserRequest.builder()
                .email("eve.holt@reqres.in")
                .password("pistol")
                .build();
    }

    private void validateStatusCode(Response response, int expectedStatusCode, SoftAssert softAssert) {
        softAssert.assertEquals(response.statusCode(), expectedStatusCode, "Unexpected status code");
    }

    private void validateToken(Response response, SoftAssert softAssert) {
        String token = response.jsonPath().getString("token");
        softAssert.assertNotNull(token, "Token is null");
        softAssert.assertFalse(token.isEmpty(), "Token is empty");
    }

    private void validateErrorField(Response response, SoftAssert softAssert) {
        String error = response.jsonPath().getString("error");
        softAssert.assertNotNull(error, "Error field is null");
        softAssert.assertFalse(error.isEmpty(), "Error field is empty");
    }

    private void validateResponseTime(Response response, long maxTimeMs, SoftAssert softAssert) {
        softAssert.assertTrue(response.getTime() < maxTimeMs, "Response time exceeded " + maxTimeMs + "ms");
    }
}