package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VisitUsPage {
    WebDriver driver;

    public VisitUsPage(WebDriver driver){
        this.driver = driver;
    }

    By upcomingEventsLink = By.linkText("Upcoming Events");
    By scheduleTourLink = By.linkText("Schedule a Campus Tour");
    By virtualTourLink = By.linkText("Virtual Tour");

    public String getPageTitle(){
        return driver.getTitle();
    }

    public boolean isUpcomingEventsDisplayed(){
        return driver.findElement(upcomingEventsLink).isDisplayed();
    }

    public boolean isScheduleTourDisplayed(){
        return driver.findElement(scheduleTourLink).isDisplayed();
    }

    public boolean isVirtualTourDisplayed(){
        return driver.findElement(virtualTourLink).isDisplayed();
    }
}
