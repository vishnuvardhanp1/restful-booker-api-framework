package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;
import utility.ConfigReader;

public class BaseTest {

    protected static String token;
    protected static int bookingId;
    protected Logger logger;

    @BeforeMethod
    public void setup() {

        // Initialize Logger
        logger = LogManager.getLogger(this.getClass());

        // Set Base URI
        RestAssured.baseURI = ConfigReader.get("base.url");

        logger.info("======================================");
        logger.info("Framework Initialization Started");
        logger.info("Base URL : {}", RestAssured.baseURI);
        logger.info("======================================");
    }

}
