package org.example.Pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Core.Page;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

public class LoginPage extends Page {
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorAlert;

    //private WebDriver driver; //menyimpan driver
    public LoginPage(WebDriver driver) {
        super(driver);
        //this.driver = driver; //menyimpan instance driver
        PageFactory.initElements(driver, this);

    }

    public void login(String username, String password) {
        log.info("Logging in with username: {}", username);
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        takePreLoginScreenshot("AfterLogin");
        loginButton.click();
    }
    private void takePreLoginScreenshot(String AfterLogin) {
        try {
            byte[] ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(Paths.get("screenshots"));
            Files.write(Paths.get("screenshots/preLogin_" + System.currentTimeMillis() + ".png"), ss);
        } catch (Exception e) {}
    }

    public String getFailedLoginErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.visibilityOf(errorAlert));
        return errorAlert.getText().trim();
    }

    public boolean isErrorMessageDisplayed(Properties config) {
        String expectedErrorMessage = config.getProperty("errorMessage");
        String actualErrorMessage = this.getFailedLoginErrorMessage();
        return actualErrorMessage.contains(expectedErrorMessage);
    }
}
