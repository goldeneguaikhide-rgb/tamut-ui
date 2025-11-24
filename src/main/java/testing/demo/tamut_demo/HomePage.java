package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // waits for slower pages
    }

    // ===================== Hover & Menu Clicks =====================

    // Hover over "Academics" menu
    public void hoverAcademics() {
        WebElement academicsMenu = driver.findElement(By.linkText("Academics"));
        Actions actions = new Actions(driver);
        actions.moveToElement(academicsMenu).perform();
    }

    // Click "Academic Programs" after hovering
    public void clickAcademicPrograms() {
        WebElement academicPrograms = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Academic Programs")));
        academicPrograms.click();

        // Wait until Computer Science section is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h3[contains(text(),'Computer Science')]")));
    }

    // Submenu visibility checks
    public boolean isUndergradVisible() {
        return driver.findElement(By.linkText("Undergraduate Programs")).isDisplayed();
    }

    public boolean isGraduateVisible() {
        return driver.findElement(By.linkText("Graduate Programs")).isDisplayed();
    }

    public boolean isDoctorateVisible() {
        return driver.findElement(By.linkText("Doctorate Program")).isDisplayed();
    }

    public boolean isOnlineVisible() {
        return driver.findElement(By.linkText("Online Programs")).isDisplayed();
    }

    // ===================== Computer Science Page =====================

    // Click "Learn More" for Computer Science
    public void clickCSLearnMore() {
        WebElement csLearnMore = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='computer-science/index.html']")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", csLearnMore);
        csLearnMore.click();
    }

    // ===================== Visit Us =====================

    public void clickVisitUs() {
        WebElement visitUs = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Visit Us")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", visitUs);
        visitUs.click();
    }

    // ===================== Search =====================

    // Enter text in search box and press Enter
    public void searchFor(String query) {
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("searchBox"))); // input has id="searchBox"
        searchBox.clear();
        searchBox.sendKeys(query);
        searchBox.submit();
    }

    // Click first search result linking to Computer Science
    public void clickFirstSearchResult() {
        WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'computer-science/index.html')]")));
        firstResult.click();
    }
    
 // ===================== Women Search =====================

 // Click the first search result that contains “Women”
 public void clickFirstWomenResult() {
     WebElement firstWomen = wait.until(ExpectedConditions.elementToBeClickable(
             By.xpath("//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'women')]")
     ));
     firstWomen.click();
 }

 // Verify the first search result contains "Women tamut"
 public boolean isWomenTamutResultDisplayed() {
     try {
         WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                 By.xpath("//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'women tamut')]")
         ));
         return result.isDisplayed();
     } catch (Exception e) {
         return false;
     }
 }

}
