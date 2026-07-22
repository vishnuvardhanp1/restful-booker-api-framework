package testcases;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import specifications.RequestSpecifications;
import specifications.ResponseSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class GetBookingTest extends BaseTest {
	@Test(priority = 1)
	public void verifyGetBooking() {

	    logger.info("********** Get Booking Test Started **********");

	    Response response = given()
	            .spec(RequestSpecifications.getRequestSpecification())
	            .pathParam("bookingId", bookingId)

	        .when()
	            .get(ConfigReader.get("getBooking.endpoint"));
	    AllureUtils.attachRequest("GET " + ConfigReader.get("getBooking.endpoint"));
	    AllureUtils.attachResponse(response.asPrettyString());
	    response.prettyPrint();

	    response.then()
        .spec(ResponseSpecifications.getResponseSpecification())
	            .header("Content-Type", containsString("application/json"))
	            .time(lessThan(5000L))
	            .body(matchesJsonSchemaInClasspath("BookingSchema.json"))
	            .body("firstname", equalTo("John"))
	            .body("lastname", equalTo("Smith"))
	            .body("totalprice", equalTo(111))
	            .body("depositpaid", equalTo(true))
	            .body("additionalneeds", equalTo("Breakfast"));

	    logger.info("********** Get Booking Test Passed **********");
	}

    @Test(priority = 2)
    public void verifyGetBookingWithInvalidBookingId() {

        logger.info("********** Invalid Get Booking Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .pathParam("bookingId", ConfigReader.get("invalidBookingId"))

            .when()
                .get(ConfigReader.get("getBooking.endpoint"));
        AllureUtils.attachRequest("GET Booking ID : " + ConfigReader.get("invalidBookingId"));
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        response.then()
        .statusCode(404);

        logger.info("********** Invalid Get Booking Test Passed **********");
    }
}