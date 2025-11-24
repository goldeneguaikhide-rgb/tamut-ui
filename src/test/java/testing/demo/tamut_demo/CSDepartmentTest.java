package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class CSDepartmentTest {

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
    public void verifyCSDepartmentPage() {
        // Hover over "Academics" menu
        Actions actions = new Actions(driver);
        WebElement academicsMenu = driver.findElement(By.linkText("Academics"));
        actions.moveToElement(academicsMenu).perform();

        // Click "Academic Programs"
        WebElement academicPrograms = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Academic Programs")
        ));
        academicPrograms.click();

        // Scroll to Computer Science "Learn More" and click
        WebElement learnMore = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='computer-science/index.html' and text()='Learn More']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", learnMore);
        learnMore.click();

        // Verify CS Department page loaded
        WebElement accreditationLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Accreditation")
        ));
        WebElement facultyLink = driver.findElement(By.linkText("Faculty"));
        WebElement applyHereLink = driver.findElement(By.linkText("Apply Here"));
        WebElement visitUsLink = driver.findElement(By.linkText("Visit Us"));

        Assert.assertTrue(accreditationLink.isDisplayed(), "Accreditation link not displayed");
        Assert.assertTrue(facultyLink.isDisplayed(), "Faculty link not displayed");
        Assert.assertTrue(applyHereLink.isDisplayed(), "Apply Here link not displayed");
        Assert.assertTrue(visitUsLink.isDisplayed(), "Visit Us link not displayed");

        // Click Visit Us and verify page title
        visitUsLink.click();
        WebElement upcomingEvents = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Upcoming Events")
        ));
        WebElement scheduleTour = driver.findElement(By.linkText("Schedule a Campus Tour"));
        WebElement virtualTour = driver.findElement(By.linkText("Virtual Tour"));

        Assert.assertTrue(upcomingEvents.isDisplayed(), "Upcoming Events link not displayed");
        Assert.assertTrue(scheduleTour.isDisplayed(), "Schedule a Campus Tour link not displayed");
        Assert.assertTrue(virtualTour.isDisplayed(), "Virtual Tour link not displayed");

        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Visit Us"), "Visit Us page title not found");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
