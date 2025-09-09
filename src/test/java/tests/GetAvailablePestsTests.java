package tests;

import config.TestRunner;
import request.RequestBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

/**
 * Test class to validate fetching available pets from Petstore API.
 */

public class GetAvailablePestsTests extends TestRunner {

    @Test(testName = "List available pets")
    public void listAvailablePetsTest() {
        Response response = RequestBuilder.getRequest(getBaseUrl(), "/pet/findByStatus?status=available");
        assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        JsonPath jsonPath = response.jsonPath();
        List<String> petNames = jsonPath.getList("name");

        // Validate not empty list of available pets
        assertFalse(petNames.isEmpty(), "There should be at least one available pet");
    }
}
