//untuk menginisiasi web driver
package org.example.Core;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.PageFactory;

public class Page {
    protected WebDriver driver;
    public Page(WebDriver driver) {
        // Lakukan pengecekan NULL di sini
        if (driver == null) {
            throw new RuntimeException("WebDriver instance is NULL. Setup or DriverManager.getDriver() failed.");
        } else {
            // Jika tidak Null
            this.driver = driver;
        }
        //PageFactory.initElements(driver, this); //
    }
}
