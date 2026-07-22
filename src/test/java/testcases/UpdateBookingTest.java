package testcases;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.CreateBookingPayload;
import payloads.UpdateBookingPayload;
import pojo.Booking;
import specifications.RequestSpecifications;
import specifications.ResponseSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class UpdateBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyUpdateBooking() throws JsonProcessingException {
      
        logger.info("********** Update Booking Test Started **********");
        Booking booking = UpdateBookingPayload.UpdateBookingPojo();
        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .cookie("token", token)
                .pathParam("bookingId", bookingId)
                .body(booking)

        .when()
                .put(ConfigReader.get("updateBooking.endpoint"));
        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = objectMapper.writeValueAsString(booking);
        AllureUtils.attachRequest(requestBody);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();
        logger.info("********** Update Started **********" + bookingId);
        response.then()
        .spec(ResponseSpecifications.getResponseSpecification())
                .header("Content-Type", containsString("application/json"))
                .time(lessThan(5000L))
                .body(matchesJsonSchemaInClasspath("BookingSchema.json"))
                .body("firstname", equalTo("John"))
                .body("lastname", equalTo("Smith"))
                .body("totalprice", equalTo(1110))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2026-08-20"))
                .body("bookingdates.checkout", equalTo("2026-08-25"))
                .body("additionalneeds", equalTo("Breakfast"));

        logger.info("********** Update Booking Test Passed **********");
    
    }

    @Test(priority = 2)
    public void verifyUpdateBookingWithoutToken() {

        logger.info("********** Update Booking Without Token Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .pathParam("bookingId", bookingId)
                .body(UpdateBookingPayload.updateBooking())

        .when()
                .put(ConfigReader.get("updateBooking.endpoint"));
        AllureUtils.attachRequest(UpdateBookingPayload.updateBooking());
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
                .statusCode(403);

        logger.info("********** Update Booking Without Token Test Passed **********");
    }
}
