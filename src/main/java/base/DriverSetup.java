package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.time.Duration;
import java.util.Collections;

public class DriverSetup {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverSetup() {}

    public static WebDriver initializeDriver(String browser) {
        WebDriver webDriver = null;

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            
            ChromeOptions options = new ChromeOptions();
            
            //HEADLESS CONFIGURATION
            options.addArguments("--headless=new"); // Modern headless mode
            options.addArguments("--window-size=1920,1080"); // Force Desktop Viewport
            
            
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--incognito");
            options.addArguments("--remote-allow-origins=*");
            
            
            options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
            
            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.setExperimentalOption("useAutomationExtension", false);
            
            
            options.setPageLoadStrategy(PageLoadStrategy.EAGER); 
            
            webDriver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            
            EdgeOptions options = new EdgeOptions();
            
            // --- HEADLESS CONFIGURATION ---
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--inprivate");
            options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
            
            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.setExperimentalOption("useAutomationExtension", false);
            
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            
            webDriver = new EdgeDriver(options);
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.set(webDriver);
        return getDriver();
    }
    
    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}