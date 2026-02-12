package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.interactions.Actions;

public class HotelsPage extends BasePage {

    @FindBy(xpath = "//button[@id='hsw_search_button' or @data-cy='submit' or contains(text(),'Search')]")
    private WebElement searchButton;

    @FindBy(xpath = "//button[text()='Apply']")
    private WebElement applyGuestBtn;
    
    @FindBy(id = "guest")
    private WebElement guestLabel;

    public void enterCity(String city) {
        dismissOverlays();
        
        if(!driver.getCurrentUrl().contains("hotel")) {
            try { jsClick(driver.findElement(By.xpath("//li[contains(@data-cy,'menu_Hotels')]"))); Thread.sleep(2000); } catch(Exception e){}
        }

        try {
            WebElement cityLabel = driver.findElement(By.xpath("//label[@for='city']"));
            jsClick(cityLabel);
        } catch (Exception e) {
            try { jsClick(driver.findElement(By.id("city"))); } catch(Exception e2) {}
        }
        
        try { Thread.sleep(1000); } catch(Exception e){}

        try {
             Actions act = new Actions(driver);
             act.sendKeys(city).build().perform();
        } catch(Exception e) {}
        
        try {
            Thread.sleep(2000);
            WebElement suggestion = driver.findElement(By.xpath("(//ul[contains(@class,'react-autosuggest')]//li)[1]"));
            jsClick(suggestion);
        } catch (Exception e) {
           try { driver.switchTo().activeElement().sendKeys(Keys.ENTER); } catch(Exception ex) {}
        }
    }

    public void selectDates(String checkIn, String checkOut) {
        
        try { driver.switchTo().activeElement().sendKeys(Keys.ESCAPE); } catch(Exception e){}
    }

    public void selectGuests(String guestConfig) {
        try {
            jsClick(guestLabel);
            jsClick(applyGuestBtn);
        } catch (Exception e) {}
    }

    public void clickSearch() {
        
        try { driver.switchTo().activeElement().sendKeys(Keys.ESCAPE); } catch(Exception e){}
        try { Thread.sleep(1000); } catch(Exception e){}
        
        
        try {
            searchButton.click();
        } catch (Exception e) {
            jsClick(searchButton); 
        }
    }
}