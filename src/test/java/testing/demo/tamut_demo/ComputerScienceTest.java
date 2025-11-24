package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ComputerScienceTest {
    WebDriver driver;
    HomePage homePage;
    ComputerSciencePage csPage;
    VisitUsPage visitUsPage;

    @BeforeClass
    public void setUp() {
        // Automatically sets up correct ChromeDriver version
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tamut.edu");

        homePage = new HomePage(driver);
        csPage = new ComputerSciencePage(driver);
        visitUsPage = new VisitUsPage(driver);
    }

    @Test
    public void verifyComputerScienceSearch() {
        homePage.searchFor("Computer Science");
        homePage.clickFirstSearchResult();

        // Verify links on Computer Science page
        Assert.assertTrue(csPage.isAccreditationDisplayed());
        Assert.assertTrue(csPage.isFacultyDisplayed());
        Assert.assertTrue(csPage.isApplyHereDisplayed());
        Assert.assertTrue(csPage.isVisitUsDisplayed());

        // Click Visit Us
        csPage.clickVisitUs();

        // Verify Visit Us page elements
        Assert.assertTrue(visitUsPage.isUpcomingEventsDisplayed());
        Assert.assertTrue(visitUsPage.isScheduleTourDisplayed());
        Assert.assertTrue(visitUsPage.isVirtualTourDisplayed());
        Assert.assertTrue(visitUsPage.getPageTitle().contains("Visit Us"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
