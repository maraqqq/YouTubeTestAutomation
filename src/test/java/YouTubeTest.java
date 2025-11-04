package com.example.youtube;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class YouTubeTest{
    private WebDriver driver;
    private WebDriverWait wait;
    @BeforeEach
    void setUp() {
        // Setează path-ul către driverul Edge descărcat manual
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\PC\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        // WebDriverWait cu timeout de 10 secunde
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @Test
    void searchComputerAndCheckHeader() {
        System.out.println("Pornește testul YouTube ")
        // Deschide YouTube
        driver.get("https://www.youtube.com");
        // Așteaptă să apară bara de căutare
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search_query")));
        // Introduce termenul "computer" și apasă Enter
        searchBox.sendKeys("computer");
        searchBox.sendKeys(Keys.ENTER);
        // Așteaptă să apară antetul YouTube (logo-ul)
        WebElement youtubeHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("logo")));
        // Verifică dacă antetul este afișat
        assertTrue(youtubeHeader.isDisplayed(), "Antetul YouTube nu este vizibil!");
        System.out.println("Antetul YouTube este afișat corect.");
    }
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browserul s-a închis!");
        }
    }
}


