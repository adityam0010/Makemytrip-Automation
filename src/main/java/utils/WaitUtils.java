package utils;

import base.DriverSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {

    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    public static WebElement waitForVisibility(WebElement element) {
        WebDriverWait wait = new WebDriverWait(DriverSetup.getDriver(), TIMEOUT);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForClickability(WebElement element) {
        WebDriverWait wait = new WebDriverWait(DriverSetup.getDriver(), TIMEOUT);
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean waitForUrlToContain(String fraction) {
        WebDriverWait wait = new WebDriverWait(DriverSetup.getDriver(), TIMEOUT);
        return wait.until(ExpectedConditions.urlContains(fraction));
    }
    
    
    public static void hardWait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}