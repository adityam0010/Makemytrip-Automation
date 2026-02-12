package stepdefinitions;

import pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import base.DriverSetup;
import utils.TestContext;
import org.openqa.selenium.By;

public class CommonSteps {

    HomePage homePage = new HomePage();

    @Given("I am on the MakeMyTrip application")
    public void i_am_on_the_make_my_trip_application() {
        TestContext.setModule("Flights"); 
        
        
        boolean loaded = false;
        for(int i=0; i<5; i++) {
            if(homePage.isLogoDisplayed()) {
                loaded = true;
                break;
            }
            
            try {
                if(DriverSetup.getDriver().findElement(By.className("fsw")).isDisplayed()) {
                    loaded = true;
                    break;
                }
            } catch(Exception e) {}
            try { Thread.sleep(1000); } catch(Exception e){}
        }
        Assert.assertTrue(loaded, "MakeMyTrip Homepage did not load correctly.");
    }

    @Given("I handle the login popup if it appears")
    public void i_handle_the_login_popup_if_it_appears() {
        homePage.handleLoginPopup();
    }

    @Then("I should be navigated to the {string} page")
    public void i_should_be_navigated_to_the_page(String pageName) {
        try { Thread.sleep(3000); } catch(Exception e){}
        String url = DriverSetup.getDriver().getCurrentUrl();
        
        if (pageName.contains("Flight")) {
             Assert.assertTrue(url.contains("search") || url.contains("flight"), "Flight Search Failed. URL: " + url);
        } else if (pageName.contains("Train")) {
            Assert.assertTrue(url.contains("rail") || url.contains("train") || url.contains("listing"), "Train Search Failed. URL: " + url);
        } else if (pageName.contains("Hotel")) {
            Assert.assertTrue(url.contains("hotel") || url.contains("search"), "Hotel Search Failed. URL: " + url);
        }
    }
}