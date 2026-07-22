package testcases;

import static io.restassured.RestAssured.given;

import com.fasterxml.jackson.core.JsonProcessingException;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.greaterThan;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.CreateBookingPayload;
import pojo.Booking;
import pojo.CreateBookingResponse;
import specifications.RequestSpecifications;
import specifications.ResponseSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class CreateBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyCreateBooking() throws JsonProcessingException {

        logger.info("********** Create Booking Test Started **********");
        Booking booking = CreateBookingPayload.createValidPojo();
        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                //.body(CreateBookingPayload.createValidBooking())
                .body(booking)
                .when()
                .post(ConfigReader.get("createBooking.endpoint"));
        //AllureUtils.attachRequest(CreateBookingPayload.createValidBooking());
        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = objectMapper.writeValueAsString(booking);
        AllureUtils.attachRequest(requestBody);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();
        CreateBookingResponse createBookingResponse =
                response.as(CreateBookingResponse.class);
       // bookingId = response.jsonPath().getInt("bookingid");
        bookingId = createBookingResponse.getBookingid(); 
        response.then()
        .spec(ResponseSpecifications.getResponseSpecification())
        .body("bookingid", greaterThan(0));

       

        logger.info("Booking ID : " + bookingId);

        

        logger.info("********** Create Booking Test Passed **********");
    }

  

}
