package test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Core.ConfigReader;
import org.example.Core.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

//import static org.example.core.DriverManager.driver;

public class BaseTes {
    private static final Logger log = LogManager.getLogger(BaseTes.class);

    protected static Properties config;
    public WebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void loadConfig() {
        String env = System.getProperty("env"); // -Penv=production
        env = (env == null || env.isEmpty()) ? "staging" : env;
        config = ConfigReader.loadProperties();

        log.info("Loaded config env: {}", env);
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("firefox") String browser) {
        // Panggil initDriver tanpa parameter
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().get(config.getProperty("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver(); //untuk cleanup setelah test di eksekusi
    }

    protected void clearSession() {
        if (DriverManager.getDriver() != null) {
            log.info("Clearing session and cookies manually...");
            DriverManager.getDriver().manage().deleteAllCookies();
            DriverManager.getDriver().navigate().refresh();
            log.info("Session cleared and page refreshed");
        }
    }

}