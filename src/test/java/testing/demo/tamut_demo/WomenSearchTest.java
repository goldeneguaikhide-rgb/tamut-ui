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

public class WomenSearchTest {

    WebDriver driver;
    WebDriverWait wait;
    HomePage homePage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tamut.edu");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        homePage = new HomePage(driver);
    }

    @Test
    public void verifyWomenForAMTexarkanaPage() {
        // Step 2: Search for "Women"
        homePage.searchFor("Women");

        // Step 3: Click the first result (the correct link)
        WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'/alumni/wam/index.html')]")
        ));
        firstResult.click();

        // Verify key elements on the page
        WebElement scholarshipLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Make a Scholarship Donation")
        ));
        WebElement joinLink = driver.findElement(By.linkText("Join Women for A&M-Texarkana"));

        Assert.assertTrue(scholarshipLink.isDisplayed(), "Scholarship link not displayed");
        Assert.assertTrue(joinLink.isDisplayed(), "Join Women for A&M-Texarkana link not displayed");

        // Verify page title
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Women for A&M-Texarkana"),
                "Page title does not contain 'Women for A&M-Texarkana'");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
