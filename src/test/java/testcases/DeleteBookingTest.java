package testcases;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import specifications.RequestSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class DeleteBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyDeleteBooking() {

        logger.info("********** Delete Booking Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .cookie("token", token)
                .pathParam("bookingId", bookingId)

        .when()
                .delete(ConfigReader.get("deleteBooking.endpoint"));
        AllureUtils.attachRequest("DELETE Booking ID : " + bookingId);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
                .statusCode(201);

        logger.info("********** Delete Booking Test Passed **********");
    }

    @Test(priority = 2)
    public void verifyDeleteBookingWithoutToken() {

        logger.info("********** Delete Booking Without Token Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .pathParam("bookingId", bookingId)

        .when()
                .delete(ConfigReader.get("deleteBooking.endpoint"));
        AllureUtils.attachRequest("DELETE Booking ID : " + bookingId);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
                .statusCode(403);

        logger.info("********** Delete Booking Without Token Test Passed **********");
    }
    
    @Test(priority = 3)
    public void verifyDeletedBookingNotFound() {

        logger.info("********** Verify Deleted Booking Test Started **********");

        Response response = given()
                .contentType(ContentType.JSON)
                .pathParam("bookingId", bookingId)

        .when()
                .get(ConfigReader.get("getBooking.endpoint"));
        AllureUtils.attachRequest("DELETE Booking ID : " + bookingId);
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
                .statusCode(404);

        logger.info("********** Verify Deleted Booking Test Passed **********");
    }

}
