package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverSetup.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    protected void jsClick(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", element);
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void dismissOverlays() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("var elements = document.getElementsByClassName('coachmark'); while(elements.length > 0){elements[0].parentNode.removeChild(elements[0]);}");
            
            try {
                WebElement close = driver.findElement(By.cssSelector(".commonModal__close"));
                if(close.isDisplayed()) close.click();
            } catch(Exception e) {}

            try {
                WebElement adClose = driver.findElement(By.id("webklipper-publisher-widget-container-notification-close-div"));
                if(adClose.isDisplayed()) adClose.click();
            } catch(Exception e) {}

            
            
        } catch (Exception e) {
        }
    }
}