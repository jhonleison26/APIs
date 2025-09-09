package tests;

import config.TestRunner;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import request.RequestBuilder;

import static org.testng.Assert.assertEquals;

/**
 * Test class to validate user logout functionality in Petstore API.
 */

public class LogoutUserTests extends TestRunner {

    @Test(testName = "Logout user successfully")
    public void logoutUserTest() {
        // 1) Call the logout endpoint
        Response response = RequestBuilder.getRequest(getBaseUrl(), "/user/logout");

        // 2) Verify status code
        assertEquals(response.getStatusCode(), 200, "Status code must be 200 when logging out");

        // 3) Verify response body contains logout confirmation message
        String message = response.jsonPath().getString("message");
        assertEquals(message, "ok", "The response message should be 'ok'");
    }
}
