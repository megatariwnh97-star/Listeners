package org.example.Core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

//import java.time.Duration;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser) {
        if (driver.get() != null) {
            return; // driver sudah pernah dibuat
        }
        WebDriver webDriver;
        if (browser == null || browser.isEmpty()) {
            browser = "firefox"; // default
        }
        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                // Untuk CI/CD atau GitHub Actions
                if (isCI()) {
                    firefoxOptions.addArguments("--headless");
                    firefoxOptions.addArguments("--width=1920");
                    firefoxOptions.addArguments("--height=1080");
                }
                webDriver = new FirefoxDriver(firefoxOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (isCI()) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--no-sandbox");
                    chromeOptions.addArguments("--disable-dev-shm-usage");
                }
                webDriver = new ChromeDriver(chromeOptions);
                break;
        }
        // Simpan instance
        DriverManager.setDriver(webDriver);
        // Konfigurasi
        webDriver.manage().window().maximize();
        //webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException("Driver belum diinisialisasi! Panggil DriverManager.initDriver() dulu.");
        }
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver); //untuk menetapkan (set) instance WebDriver yang spesifik (misalnya, ChromeDriver atau FirefoxDriver) ke ThreadLocal
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
    private static boolean isCI() {
        String ci = System.getenv("GITHUB_ACTIONS");
        return ci != null && ci.equalsIgnoreCase("true");
    }
}