package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.greaterThan;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utility.ConfigReader;

public class GetBookingIdsTest extends BaseTest {

    @Test(priority = 1)
    public void verifyGetBookingIds() {

        logger.info("********** Get Booking IDs Test Started **********");

        Response response = given()
                .contentType(ContentType.JSON)

            .when()
                .get(ConfigReader.get("getBookingIds.endpoint"));

        response.prettyPrint();

        response.then()
        .statusCode(200)
        .body("bookingid", greaterThan(0));

        logger.info("Total Booking IDs : "
                + response.jsonPath().getList("bookingid").size());

        logger.info("********** Get Booking IDs Test Passed **********");
    }

    @Test(priority = 2)
    public void verifyGetBookingIdsWithInvalidQueryParam() {

        logger.info("********** Invalid Get Booking IDs Test Started **********");

        Response response = given()
                .contentType(ContentType.JSON)
                .queryParam("firstname", "@@@###")

            .when()
                .get(ConfigReader.get("getBookingIds.endpoint"));

        response.prettyPrint();

        response.then()
        .statusCode(200)
        .body("$", empty());
        logger.info("Verified empty response for invalid query parameter.");

        logger.info("********** Invalid Get Booking IDs Test Passed **********");
    }

}
