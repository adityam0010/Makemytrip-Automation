package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String PROPERTY_FILE_PATH = "src/main/resources/config.properties";

    /*
     Static block to load properties once when the class is accessed.
     */
    static {
        try {
            FileInputStream fileInputStream = new FileInputStream(PROPERTY_FILE_PATH);
            properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration.properties not found at " + PROPERTY_FILE_PATH);
        }
    }

    /*
     Generic method to get any property by key.
     @param key The key name from config.properties
     @return The value associated with the key
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /*
     specialized method to get the Application URL.
      @return The URL string
     */
    public static String getUrl() {
        String url = properties.getProperty("url");
        if (url != null) return url;
        else throw new RuntimeException("url not specified in the config.properties file.");
    }

    /*
     specialized method to get the Browser type.
     @return The browser string (chrome/edge)
     */
    public static String getBrowser() {
        String browser = properties.getProperty("browser");
        if (browser != null) return browser;
        else throw new RuntimeException("browser not specified in the config.properties file.");
    }
}