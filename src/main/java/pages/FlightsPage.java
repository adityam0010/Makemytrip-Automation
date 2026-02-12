package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FlightsPage extends BasePage {

    @FindBy(xpath = "//label[@for='fromCity']") 
    private WebElement fromCityWrapper;

    @FindBy(xpath = "//input[@placeholder='From']")
    private WebElement fromInput;

    @FindBy(xpath = "//label[@for='toCity']")
    private WebElement toCityWrapper;

    @FindBy(xpath = "//input[@placeholder='To']")
    private WebElement toInput;

    @FindBy(xpath = "//a[contains(@class,'widgetSearchBtn')]") 
    private WebElement searchButton;
    
    public void selectFromLocation(String city) {
        dismissOverlays();
        try { Thread.sleep(500); } catch(Exception e){}
        
        boolean clicked = false;
        for(int i=0; i<3; i++) {
            try { jsClick(fromCityWrapper); clicked = true; break; } 
            catch(Exception e) { try { Thread.sleep(1000); } catch(Exception ex){} }
        }
        if(!clicked) try { jsClick(fromInput); } catch(Exception e){}

        try { Thread.sleep(1000); } catch(Exception e){} 
        sendKeys(fromInput, city);
        selectExactSuggestion(city);
    }

    public void selectToLocation(String city) {
     
        try { Thread.sleep(1000); } catch(Exception e){}
        
        boolean clicked = false;
        for(int i=0; i<3; i++) {
            try { 
                jsClick(toCityWrapper); 
                clicked = true; 
                break; 
            } catch(Exception e) { 
                try { Thread.sleep(1000); } catch(Exception ex){} 
            }
        }
        
        if(!clicked) try { jsClick(toInput); } catch(Exception e){}

        try { Thread.sleep(1000); } catch(Exception e){}
        sendKeys(toInput, city);
        selectExactSuggestion(city);
    }

    public void clickSearch() {
        dismissOverlays(); 
        try { driver.findElement(By.xpath("//div[contains(@class,'fsw')]")).click(); } catch(Exception e){}
        try { Thread.sleep(3000); } catch(Exception e){} 
        jsClick(searchButton);
    }

    private void selectExactSuggestion(String city) {
        try {
            Thread.sleep(2000); 
            String targetCity = city.equalsIgnoreCase("Delhi") ? "New Delhi" : city;
            String dynamicXpath = "(//ul[contains(@class,'react-autosuggest')]//li//*[contains(text(),'" + targetCity + "')])[1]";
            
            try {
                WebElement suggestion = driver.findElement(By.xpath(dynamicXpath));
                jsClick(suggestion);
            } catch (Exception e) {
                try { driver.switchTo().activeElement().sendKeys(Keys.ENTER); } 
                catch(Exception ex) { 
                    try { jsClick(driver.findElement(By.xpath("(//li[contains(@id,'react-autowhatever')])[1]"))); } catch(Exception ex2){} 
                }
            }
        } catch (Exception e) {
            System.out.println("AutoSuggest failed for: " + city);
        }
    }
}