package com.iffomko.springrest.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LoginFlowSeleniumTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @BeforeAll
    void setUpDriver() {
        boolean useRealBrowser = Boolean.parseBoolean(System.getenv().getOrDefault("USE_REAL_BROWSER", "false"));
        if (useRealBrowser) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--headless=new", "--disable-gpu", "--no-sandbox");
            try {
                driver = WebDriverManager.edgedriver().capabilities(options).create();
            } catch (RuntimeException ex) {
                System.err.println("Falling back to HtmlUnitDriver because EdgeDriver setup failed: " + ex.getMessage());
            }
        }
        if (driver == null) {
            HtmlUnitDriver fallbackDriver = new HtmlUnitDriver(true);
            fallbackDriver.setJavascriptEnabled(true);
            driver = fallbackDriver;
        }
    }

    @AfterAll
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void userCanLoginAndLogout() {
        driver.get(baseUrl("/login"));
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("password");
        driver.findElement(By.id("login-button")).click();

        waitForUrlContains("/profile");
        WebElement usernameLabel = driver.findElement(By.id("username"));
        assertThat(usernameLabel.getText()).isEqualTo("admin");

        driver.findElement(By.id("logout-button")).click();

        waitForUrlContains("/login");
        WebElement logoutMessage = driver.findElement(By.id("logout-message"));
        assertThat(logoutMessage.isDisplayed()).isTrue();
    }

    private String baseUrl(String path) {
        return "http://localhost:" + port + path;
    }

    private void waitForUrlContains(String fragment) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.urlContains(fragment));
    }
}

