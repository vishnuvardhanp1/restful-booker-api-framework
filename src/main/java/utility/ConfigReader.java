package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
    	 String filePath = System.getProperty("user.dir") + "/src/main/java/data.properties";

         // Print the full path
         System.out.println("Loading properties from: " + filePath);
         try (FileInputStream fis = new FileInputStream(filePath)) {
             prop = new Properties();
             prop.load(fis);
         } catch (IOException e) {
             throw new RuntimeException("Failed to load data.properties from: " + filePath, e);
         }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

    public static void main(String[] args) {
        System.out.println(ConfigReader.get("base.url"));
        System.out.println(ConfigReader.get("username"));
    }
}