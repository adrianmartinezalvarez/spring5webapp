package guru.springframework.spring5webapp;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BrowserTourIT {

    private static final boolean VISIBLE = Boolean.getBoolean("demo.visible");

    @LocalServerPort
    private int port;

    private ChromeDriver driver;

    @Test
    void followTheWalkthrough() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        if (!VISIBLE) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().setSize(new Dimension(1280, 900));
        driver.get("http://localhost:" + port + "/");
        checkPage("Browse the shelf", "Little Women", "Frankenstein");
        var query = driver.findElement(By.id("query"));
        query.sendKeys("Austen", Keys.ENTER);
        checkPage("Search for Austen", "Persuasion", "Pride and Prejudice");
        assertEquals(2, driver.findElements(By.tagName("article")).size());
        compactView();
        query = driver.findElement(By.id("query"));
        query.clear();
        query.sendKeys("unlisted", Keys.ENTER);
        checkPage("Empty results", "No matches");
        driver.findElement(By.linkText("Show all")).click();
        checkPage("Recover the full catalog", "Little Women");
        assertEquals(6, driver.findElements(By.tagName("article")).size());
    }

    private void compactView() {
        driver.manage().window().setSize(new Dimension(412, 840));
    }

    private void checkPage(String step, String... expected) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.withMessage(step);
        for (String phrase : expected) {
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("main"), phrase));
        }
        String fits = "return document.documentElement.scrollWidth <= document.documentElement.clientWidth";
        assertEquals(Boolean.TRUE, driver.executeScript(fits), step + " should fit the viewport");
        if (VISIBLE) {
            System.out.println(step);
            TimeUnit.SECONDS.sleep(2);
        }
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

}
