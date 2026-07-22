package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import org.testng.Assert;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.AuthPayload;
import specifications.RequestSpecifications;
import utility.AllureUtils;
import utility.ConfigReader;

public class LoginAuthTest extends BaseTest {

    @Test(priority = 1)
    public void verifyValidLogin() {

        logger.info("********** Valid Login Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .body(AuthPayload.validCredentials())

                .when()
                .post(ConfigReader.get("auth.endpoint"));
        AllureUtils.attachRequest(AuthPayload.validCredentials());
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();

        token = response.jsonPath().getString("token");

        response.then()
                .statusCode(200)
                .body("token", notNullValue());

        logger.info("Generated Token : {}", token);

        logger.info("********** Valid Login Test Passed **********");
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {

        logger.info("********** Invalid Login Test Started **********");

        Response response = given()
                .spec(RequestSpecifications.getRequestSpecification())
                .body(AuthPayload.invalidCredentials())

                .when()
                .post(ConfigReader.get("auth.endpoint"));
        AllureUtils.attachRequest(AuthPayload.invalidCredentials());
        AllureUtils.attachResponse(response.asPrettyString());
        response.prettyPrint();
        System.out.println("Status Code : " + response.getStatusCode());
        response.then()
        .statusCode(200)
        .body("reason", equalTo("Bad credentials"));
        logger.info("Verified  for invalid credentials.");

        logger.info("********** Invalid Login Test Passed **********");
    }

}