package tests;

import config.TestRunner;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import model.order.OrderRequest;
import model.order.OrderResponse;
import org.testng.annotations.Test;
import request.RequestBuilder;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.testng.Assert.*;

/**
 * Test class to validate order creation in Petstore API.
 */

public class PostOrderTests extends TestRunner {

    @Test(testName = "Create order successfully")
    public void createOrderTest() {
        // 1) Get a list of available pets to buy
        Response petsResp = RequestBuilder.getRequest(getBaseUrl(), "/pet/findByStatus?status=available");
        assertEquals(petsResp.getStatusCode(), 200, "Status code must be 200 when listing pets");

        JsonPath jsonPath = petsResp.jsonPath();
        List<Integer> petIds = jsonPath.getList("id");
        assertFalse(petIds.isEmpty(), "There should be at least one available pet");

        Long petId = petIds.get(0).longValue();

        // 2) Build the order request
        Long uniqueId = System.currentTimeMillis(); // unique order ID
        String shipDate = ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT);

        OrderRequest orderReq = OrderRequest.builder()
                .id(uniqueId)
                .petId(petId)
                .quantity(1)
                .shipDate(shipDate)
                .status("placed")
                .complete(true)
                .build();

        // 3) Send POST /store/order
        Response orderResp = RequestBuilder.postRequest(getBaseUrl(), "/store/order", orderReq);
        assertEquals(orderResp.getStatusCode(), 200, "Status code must be 200 when creating an order");

        OrderResponse order = orderResp.as(OrderResponse.class);

        // 4) Validate the created order
        assertEquals(order.getId(), uniqueId, "Order ID must match the request ID");
        assertEquals(order.getPetId(), petId, "Pet ID must match the selected pet");
        assertEquals(order.getQuantity(), Integer.valueOf(1), "Quantity must be 1");
        assertEquals(order.getStatus(), "placed", "Status must be 'placed'");
        assertTrue(order.getComplete(), "Order should be marked as complete");
    }
}
