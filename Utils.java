package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Utils {

    public static void main(String[] args) {
        // Set the path to the ChromeDriver executable (downloaded separately)
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        // Initialize ChromeDriver
        WebDriver chromeDriver = new ChromeDriver();

        // Perform some operations with ChromeDriver

        // Close the ChromeDriver instance
        chromeDriver.quit();

        // Set the path to the GeckoDriver executable (downloaded separately)
        System.setProperty("webdriver.gecko.driver", "path/to/geckodriver");

        // Initialize FirefoxDriver
        WebDriver firefoxDriver = new FirefoxDriver();

        // Perform some operations with FirefoxDriver

        // Close the FirefoxDriver instance
        firefoxDriver.quit();
    }
}
