package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TrainsPage extends BasePage {

    @FindBy(xpath = "//a[@data-cy='submit' or contains(@class,'widgetSearchBtn') or contains(text(),'Search')]")
    private WebElement searchButton;

    public void enterFromStation(String station) {
        dismissOverlays();
        
        if(!driver.getCurrentUrl().contains("rail")) {
            try { jsClick(driver.findElement(By.xpath("//li[contains(@data-cy,'menu_Trains')]"))); Thread.sleep(2000); } catch(Exception e){}
        }

        try { Thread.sleep(500); } catch(Exception e){}
        
        try { jsClick(driver.findElement(By.xpath("//label[@for='fromCity']"))); } 
        catch(Exception e) { try { jsClick(driver.findElement(By.xpath("//input[contains(@placeholder,'From')]"))); } catch(Exception ex){} }
        
        try { Thread.sleep(1000); } catch(Exception e){}
        
        try {
            driver.switchTo().activeElement().sendKeys(station);
        } catch(Exception e) {}
        
        selectStationSuggestion(station);
    }

    public void enterToStation(String station) {
        try { Thread.sleep(500); } catch(Exception e){}
        
        try { jsClick(driver.findElement(By.xpath("//label[@for='toCity']"))); } 
        catch(Exception e) { try { jsClick(driver.findElement(By.xpath("//input[contains(@placeholder,'To')]"))); } catch(Exception ex){} }
        
        try { Thread.sleep(1000); } catch(Exception e){}
        
        try {
            driver.switchTo().activeElement().sendKeys(station);
        } catch(Exception e) {}
        
        selectStationSuggestion(station);
    }

    private void selectStationSuggestion(String station) {
        try {
            Thread.sleep(2000);
            try {
                WebElement exactMatch = driver.findElement(By.xpath("(//ul[@role='listbox']//li//*[contains(text(),'" + station + "')])[1]"));
                jsClick(exactMatch);
            } catch (Exception e) {
                 try { driver.switchTo().activeElement().sendKeys(Keys.ENTER); } catch(Exception ex) {}
            }
        } catch (Exception e) {
            System.out.println("Station suggestion not found for: " + station);
        }
    }

    public void clickSearch() {
        
        try { driver.switchTo().activeElement().sendKeys(Keys.ESCAPE); } catch(Exception e){}
        try { Thread.sleep(1000); } catch(Exception e){}
        
        
        try {
            searchButton.click();
        } catch(Exception e) {
            jsClick(searchButton);
        }
    }
}