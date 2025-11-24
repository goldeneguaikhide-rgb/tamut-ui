package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WomenPage {

    WebDriver driver;
    WebDriverWait wait;

    public WomenPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isScholarshipDonationVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Make a Scholarship Donation"))).isDisplayed();
    }

    public boolean isJoinWomenVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Join Women for A&M-Texarkana"))).isDisplayed();
    }

    public boolean pageTitleIsCorrect() {
        return driver.getTitle().toLowerCase().contains("women for a&m-texarkana");
    }
}
