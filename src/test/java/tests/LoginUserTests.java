package tests;

import config.TestRunner;
import request.RequestBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Test class to validate user login functionality in Petstore API.
 */

public class LoginUserTests extends TestRunner {

    @Test(testName = "Login with valid user")
    public void loginWithValidUser() throws InterruptedException {
        String username = "jhonolivares";
        String password = "123456789";

        String body = "{\n" +
                "  \"id\": 12345,\n" +
                "  \"username\": \"" + username + "\",\n" +
                "  \"firstName\": \"Jhon\",\n" +
                "  \"lastName\": \"Tester\",\n" +
                "  \"email\": \"jhon@test.com\",\n" +
                "  \"password\": \"" + password + "\",\n" +
                "  \"phone\": \"3001234567\",\n" +
                "  \"userStatus\": 0\n" +
                "}";

        Response createUserResponse = RequestBuilder.postRequest(getBaseUrl(), "/user", body);
        assertEquals(createUserResponse.getStatusCode(), 200, "User should be created successfully");

        // Espera pequeña para evitar latencia de la api Petstore
        Thread.sleep(1000);

        Response loginResponse = RequestBuilder.getRequest(getBaseUrl(),
                "/user/login?username=" + username + "&password=" + password);

        assertEquals(loginResponse.getStatusCode(), 200, "Login should return status 200");

        JsonPath jsonPath = loginResponse.jsonPath();
        String message = jsonPath.getString("message");

        assertTrue(message.contains("logged in user session"), "Response message should indicate a session was created");
    }
}

