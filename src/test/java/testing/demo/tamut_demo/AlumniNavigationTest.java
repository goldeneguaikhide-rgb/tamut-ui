package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class AlumniNavigationTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tamut.edu");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void verifyNavigationToWomenForAMTexarkana() {
        // Click "Alumni & Friends" to reveal submenu
        WebElement alumniMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Alumni & Friends")
        ));
        alumniMenu.click();

        // Verify submenu links
        WebElement orderBrick = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.partialLinkText("Order Alumni Brick")
        ));
        WebElement joinAlumni = driver.findElement(By.partialLinkText("Join the Alumni Association"));
        WebElement updateInfo = driver.findElement(By.partialLinkText("Update Alumni Information"));
        WebElement womenLink = driver.findElement(By.partialLinkText("Women for A&M"));

        Assert.assertTrue(orderBrick.isDisplayed(), "Order Alumni Brick not displayed");
        Assert.assertTrue(joinAlumni.isDisplayed(), "Join the Alumni Association not displayed");
        Assert.assertTrue(updateInfo.isDisplayed(), "Update Alumni Information not displayed");
        Assert.assertTrue(womenLink.isDisplayed(), "Women for A&M-Texarkana link not displayed");

        // Click "Women for A&M–Texarkana" link
        womenLink.click();

        // Verify target page elements
        WebElement scholarshipLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Make a Scholarship Donation")
        ));
        WebElement joinWomenLink = driver.findElement(By.linkText("Join Women for A&M-Texarkana"));
        String pageTitle = driver.getTitle();

        Assert.assertTrue(scholarshipLink.isDisplayed(), "Make a Scholarship Donation not displayed");
        Assert.assertTrue(joinWomenLink.isDisplayed(), "Join Women for A&M-Texarkana not displayed");
        Assert.assertTrue(pageTitle.contains("Women for A&M-Texarkana"), "Page title mismatch");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
