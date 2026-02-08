package com.reqres.tests;

import com.reqres.api.ClerkApi;
import com.reqres.model.UserRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

public class ClerkTests {

    @Test(description = "Link Clerk User with Clerk Sub")
    public void testLinkPro() {
        UserRequest payload = UserRequest.builder().email("user@example.com").build();
        Response response = ClerkApi.linkPro(payload);

        // Report Assertion: Status code is 201 (Created)
        Assert.assertEquals(response.statusCode(), 201);

        // Report Assertion: Email matches
        response.then().body("email", equalTo("user@example.com"));

        // Report Assertion: ID is a non-empty string
        String id = response.jsonPath().getString("id");
        Assert.assertNotNull(id);
        Assert.assertFalse(id.isEmpty());

        // Report Assertion: createdAt is a valid ISO date string
        String createdAt = response.jsonPath().getString("createdAt");
        // Regex for ISO 8601 (e.g., 2025-11-18T10:15:43.028Z)
        Assert.assertTrue(createdAt.matches("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}.*Z"),
                "createdAt should be in ISO format");
    }

    @Test(description = "Auto-link Clerk User")
    public void testAutoLinkPro() {
        Response response = ClerkApi.autoLinkPro();
        Assert.assertEquals(response.statusCode(), 201);

        // Report Assertion: Response matches schema (ID exists)
        response.then().body("id", not(emptyOrNullString()));
    }

    @Test(description = "Unlink Current User")
    public void testUnlinkPro() {
        Response response = ClerkApi.unlinkPro();
        Assert.assertEquals(response.statusCode(), 201);

        // Report Assertion: Response matches schema (ID exists)
        response.then().body("id", not(emptyOrNullString()));
    }
}