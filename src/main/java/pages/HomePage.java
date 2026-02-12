package pages;

import base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = ".commonModal__close") 
    private WebElement loginModalCloseBtn;
    
    @FindBy(xpath = "//li[@data-cy='menu_Flights']")
    private WebElement flightsMenu;

    @FindBy(xpath = "//li[@data-cy='menu_Hotels']")
    private WebElement hotelsMenu;

    @FindBy(xpath = "//li[@data-cy='menu_Trains']")
    private WebElement trainsMenu;

    @FindBy(xpath = "//a[@class='mmtLogo makeFlex']")
    private WebElement appLogo;

    public void handleLoginPopup() {
        dismissOverlays(); 
    }

    public void navigateToFlights() {
        jsClick(flightsMenu);
    }

    public void navigateToHotels() {
        jsClick(hotelsMenu);
    }

    public void navigateToTrains() {
        jsClick(trainsMenu);
    }
    
    public boolean isLogoDisplayed() {
        try {
            return appLogo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}