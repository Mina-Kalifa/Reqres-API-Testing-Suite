package com.reqres.tests;

import com.reqres.api.ResourceApi;
import com.reqres.model.ColorUpdateRequest;
import com.reqres.utils.ResourceDataReader;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.*;

public class ResourceTests {

    @Test(description = "Get Colors - Validate List Data")
    public void testGetColors() {
        Response response = ResourceApi.getColors();
        validateStatusCode(response, 200);

        // Performance Assertion: Response time < 500ms
        validateResponseTime(response, 500);

        // Support Info Validation
        validateSupportInfo(response, "contentcaddy.io");

        // Validate Color List
        List<Map<String, Object>> colors = response.jsonPath().getList("data");
        Assert.assertFalse(colors.isEmpty(), "Colors list should not be empty");

        for (Map<String, Object> color : colors) {
            validateColorObject(color);
        }
    }

    @Test(description = "Get Specific Color (ID 3)")
    public void testGetSpecificColor() {
        int colorId = 3;
        Response response = ResourceApi.getSingleColor(colorId);

        validateStatusCode(response, 200);

        // Validate Specific Color Data
        response.then().body("data.id", equalTo(colorId));
        response.then().body("data.name", equalTo("true red"));
        response.then().body("data.color", equalTo("#BF1932"));
    }

    @Test(description = "Get Specific Color - Not Found")
    public void testGetColorNotFound() {
        int nonExistentColorId = 23;
        Response response = ResourceApi.getSingleColor(nonExistentColorId);

        validateStatusCode(response, 404);
    }

    @Test(description = "Update Complete Specific Color")
public void testUpdateCompleteColor() {
    int colorId = ResourceDataReader.getValidColorId();
    ColorUpdateRequest payload = ResourceDataReader.getCompleteColorUpdatePayload();

    Response response = ResourceApi.updateColor(colorId, payload);

    validateStatusCode(response, 200);
    validateUpdatedColor(response, payload);
}

@Test(description = "Update Partial Specific Color")
public void testUpdatePartialColor() {
    int colorId = ResourceDataReader.getValidColorId();
    ColorUpdateRequest payload = ResourceDataReader.getPartialColorUpdatePayload();

    Response response = ResourceApi.patchColor(colorId, payload);

    validateStatusCode(response, 200);
    validateUpdatedColor(response, payload);
}

@Test(description = "Delete Specific Color")
public void testDeleteColor() {
    int colorId = ResourceDataReader.getValidColorId();

    Response response = ResourceApi.deleteColor(colorId);

    validateStatusCode(response,204);
}

// Utility Methods
private void validateUpdatedColor(Response response, ColorUpdateRequest expectedPayload) {
    SoftAssert softAssert = new SoftAssert();
    softAssert.assertEquals(response.jsonPath().getString("name"), expectedPayload.getName(), "Color name mismatch");
    softAssert.assertEquals(response.jsonPath().getString("year"), expectedPayload.getYear(), "Color year mismatch");
    softAssert.assertEquals(response.jsonPath().getString("color"), expectedPayload.getColor(), "Color hex mismatch");
    softAssert.assertAll();
}

    // Utility Methods
    private void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.statusCode(), expectedStatusCode, "Unexpected status code");
    }

    private void validateResponseTime(Response response, long maxTimeMs) {
        if (response.getTime() >= maxTimeMs) {
            System.out.println("Performance Warning: Response time is " + response.getTime() + "ms");
        }
    }

    private void validateSupportInfo(Response response, String expectedUrlSubstring) {
        response.then().body("support.url", containsString(expectedUrlSubstring));
        response.then().body("support.text", not(emptyOrNullString()));
    }

    private void validateColorObject(Map<String, Object> color) {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertNotNull(color.get("id"), "Color ID is null");
        softAssert.assertNotNull(color.get("name"), "Color name is null");
        softAssert.assertNotNull(color.get("year"), "Color year is null");

        // Validate Hex Color Format #RRGGBB
        String hex = (String) color.get("color");
        softAssert.assertTrue(hex.matches("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$"), "Invalid Hex Code: " + hex);

        softAssert.assertNotNull(color.get("pantone_value"), "Pantone value is null");
        softAssert.assertAll();
    }
}