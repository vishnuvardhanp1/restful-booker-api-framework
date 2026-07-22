package payloads;

import utility.ConfigReader;

public class AuthPayload {

    public static String validCredentials() {

        return "{\n"
                + "    \"username\": \"" + ConfigReader.get("username") + "\",\n"
                + "    \"password\": \"" + ConfigReader.get("password") + "\"\n"
                + "}";
    }

    public static String invalidCredentials() {

        return "{\n"
                + "    \"username\": \"" + ConfigReader.get("username") + "\",\n"
                + "    \"password\": \"" + ConfigReader.get("incorrectPassword") + "\"\n"
                + "}";
    }
}