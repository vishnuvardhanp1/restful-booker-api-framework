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
import payloads.PartialUpdateBookingPayload;
import pojo.BookingDates;
import pojo.PartialUpdateBookingRequest;
import specifications.RequestSpecifications;
import specifications.ResponseSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class PartialUpdateBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyPartialUpdateBooking() throws JsonProcessingException {

        logger.info("********** Partial Update Booking Test Started **********");
        PartialUpdateBookingRequest partialUpdateBookingRequest=PartialUpdateBookingPayload.partialUpdateBookingPojo();
        System.out.println(token);
       
        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .cookie("token", token)
                .pathParam("bookingId", bookingId)
                .body(partialUpdateBookingRequest)
        
        .when()
                .patch(ConfigReader.get("partialUpdateBooking.endpoint"));
        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = objectMapper.writeValueAsString(partialUpdateBookingRequest);
        AllureUtils.attachRequest(requestBody);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        logger.info("********** Partial Update Started ********** " + bookingId);
System.out.println( response.prettyPrint());
        response.then()
        .spec(ResponseSpecifications.getResponseSpecification())
                .header("Content-Type", containsString("application/json"))
                .time(lessThan(5000L))
                .body(matchesJsonSchemaInClasspath("BookingSchema.json"))
                .body("firstname", equalTo("John"))
                .body("lastname", equalTo("Smith"))
                .body("totalprice", equalTo(1110))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2026-10-01"))
                .body("bookingdates.checkout", equalTo("2026-10-15"))
                .body("additionalneeds", equalTo("Breakfast"));

        logger.info("********** Partial Update Booking Test Passed **********");
    }

    @Test(priority = 2)
    public void verifyPartialUpdateBookingWithoutToken() {

        logger.info("********** Partial Update Booking Without Token Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .pathParam("bookingId", bookingId)
                .body(PartialUpdateBookingPayload.partialUpdateBooking())

        .when()
                .patch(ConfigReader.get("partialUpdateBooking.endpoint"));
        AllureUtils.attachRequest(PartialUpdateBookingPayload.partialUpdateBooking());
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
                .statusCode(403);

        logger.info("********** Partial Update Booking Without Token Test Passed **********");
    }

}
