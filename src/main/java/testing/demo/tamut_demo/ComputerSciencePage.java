package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ComputerSciencePage {
    WebDriver driver;

    public ComputerSciencePage(WebDriver driver){
        this.driver = driver;
    }

    By accreditationLink = By.linkText("Accreditation");
    By facultyLink = By.linkText("Faculty");
    By applyHereLink = By.linkText("Apply Here");
    By visitUsLink = By.linkText("Visit Us");

    public boolean isAccreditationDisplayed(){
        return driver.findElement(accreditationLink).isDisplayed();
    }

    public boolean isFacultyDisplayed(){
        return driver.findElement(facultyLink).isDisplayed();
    }

    public boolean isApplyHereDisplayed(){
        return driver.findElement(applyHereLink).isDisplayed();
    }

    public boolean isVisitUsDisplayed(){
        return driver.findElement(visitUsLink).isDisplayed();
    }

    public void clickVisitUs(){
        driver.findElement(visitUsLink).click();
    }
}
