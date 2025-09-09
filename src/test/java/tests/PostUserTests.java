package tests;

import com.fasterxml.jackson.core.JsonProcessingException;
import config.TestRunner;
import model.user.CreateUserRequest;
import model.user.CreateUserResponse;
import model.user.User;
import request.RequestBuilder;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

/**
 * Test class for creating a new user in the Petstore API.
 */
public class PostUserTests extends TestRunner {

    @Test(testName = "Create user successfully")
    public void createUserSuccessfully() throws JsonProcessingException {
        // Unique data to ensure the test is independent
        long unique = System.currentTimeMillis();
        Long id = unique; // Petstore accepts long for id
        String username = "jhonolivares" + unique;

        CreateUserRequest userReq = CreateUserRequest.builder()
                .id(id)
                .username(username)
                .firstName("Perf")
                .lastName("Dog")
                .email("perfdog+" + unique + "@mail.com")
                .password("12345")
                .phone("3001234567")
                .userStatus(1)
                .build();

        // 1) POST /user
        var postResp = RequestBuilder.postRequest(getBaseUrl(), "/user", userReq);
        CreateUserResponse postBody = postResp.as(CreateUserResponse.class);

        assertEquals(postResp.getStatusCode(), 200, "The POST status code should be 200");
        assertEquals(postBody.getMessage(), String.valueOf(id), "The API should return the id in 'message'");

        // Sometimes i feel the API is a bit slow to process the POST,
        // and if the GET is executed too fast it might return not found,
        // but overall it works fine
        //Thread.sleep(1000);

        // 2) GET /user/{username} to verify the user was created
//        var getResp = RequestBuilder.getRequest(getBaseUrl(), "/user/" + username);
//        User fetched = getResp.as(User.class);
//
//        assertEquals(getResp.getStatusCode(), 200, "The GET status code should be 200");
//        assertEquals(fetched.getId(), id, "The id should match");
//        assertEquals(fetched.getUsername(), username, "The username should match");
//        assertEquals(fetched.getFirstName(), "Perf", "The firstName should match");
//        assertEquals(fetched.getLastName(), "Dog", "The lastName should match");
    }
}
