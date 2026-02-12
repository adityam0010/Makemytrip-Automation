package hooks;

import base.ConfigReader;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.TestContext; // Import Context

public class Hooks {

    private WebDriver driver;

    @Before
    public void setup() {
        // 1. Reset Context
        TestContext.setModule("Flights");
        
        // 2. Initialize Driver
        String browser = ConfigReader.getBrowser();
        driver = DriverSetup.initializeDriver(browser);
        driver.get(ConfigReader.getUrl());
    }

    @After
    public void tearDown(Scenario scenario) {
        // Capture Screenshot on Failure
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Scenario Screenshot");
        }
        
        // Close Browser
        DriverSetup.quitDriver();
    }
}