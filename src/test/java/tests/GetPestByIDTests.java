package tests;

import config.TestRunner;
import request.RequestBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

/**
 * Test class to validate Pet endpoints in Petstore API.
 */
public class GetPestByIDTests extends TestRunner {

    @Test(testName = "Get a specific pet by ID")
    public void getSpecificPetTest() {
        Response petResp = RequestBuilder.getRequest(getBaseUrl(), "/pet/" + "9223372016900012000");
        assertEquals(petResp.getStatusCode(), 200, "Status code should be 200 when getting a pet");

        // validate the pet details
        JsonPath petJson = petResp.jsonPath();
        Integer id = petJson.getInt("id");
        String name = petJson.getString("name");

        assertNotNull(id, "Pet id should not be null");
        assertNotNull(name, "Pet name should not be null");
    }
}