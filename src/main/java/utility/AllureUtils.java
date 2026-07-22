package utility;

import java.io.ByteArrayInputStream;

import io.qameta.allure.Allure;

public class AllureUtils {

    public static void attachRequest(String request) {

        Allure.addAttachment(
                "API Request",
                new ByteArrayInputStream(request.getBytes()));
    }

    public static void attachResponse(String response) {

        Allure.addAttachment(
                "API Response",
                new ByteArrayInputStream(response.getBytes()));
    }

}
