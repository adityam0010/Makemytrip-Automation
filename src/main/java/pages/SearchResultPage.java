package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class SearchResultPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,'listingCard')]")
    private List<WebElement> flightList;

    public int getFlightCount() {
        return flightList.size();
    }

    public void applyNonStopFilter() {
        dismissOverlays();
        try {
           Thread.sleep(2000);
           
           try {
               jsClick(driver.findElement(By.xpath("//*[contains(text(),'Non Stop')]")));
           } catch (Exception e) {
               
               jsClick(driver.findElement(By.xpath("//p[contains(text(),'Non Stop')]")));
           }
        } catch(Exception e) {
            System.out.println("Non-Stop filter not found via Locator");
        }
    }

    public void sortByPrice() {
        dismissOverlays();
        try {
            Thread.sleep(3000); 
            
            List<WebElement> sortOptions = driver.findElements(By.xpath("//span[text()='Price']"));
            
            boolean clicked = false;
            for(WebElement opt : sortOptions) {
                if(opt.isDisplayed()) {
                    jsClick(opt);
                    clicked = true;
                    break;
                }
            }
            
            
            if(!clicked) {
                jsClick(driver.findElement(By.xpath("(//*[contains(@class,'sort')]//*[contains(text(),'Price')])[1]")));
            }
        } catch (Exception e) {
            System.out.println("Could not click Sort By Price: " + e.getMessage());
        }
    }
}