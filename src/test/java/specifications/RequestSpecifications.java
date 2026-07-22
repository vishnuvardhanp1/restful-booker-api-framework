package specifications;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import utility.ConfigReader;

public class RequestSpecifications {

    public static RequestSpecification getRequestSpecification() {

    	 return new RequestSpecBuilder()
                 .setBaseUri(ConfigReader.get("base.url"))
                 .setContentType(ContentType.JSON)
                 .build();
    }
}