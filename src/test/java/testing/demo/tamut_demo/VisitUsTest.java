package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class VisitUsTest {
    WebDriver driver;
    HomePage homePage;
    VisitUsPage visitUsPage;

    @BeforeClass
    public void setUp() {
        // Automatically sets up correct ChromeDriver version
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tamut.edu");

        homePage = new HomePage(driver);
        visitUsPage = new VisitUsPage(driver);
    }

    @Test
    public void verifyVisitUsPage() {
        homePage.clickVisitUs();
        Assert.assertTrue(visitUsPage.getPageTitle().contains("Visit Us"), "Visit Us page not displayed!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
