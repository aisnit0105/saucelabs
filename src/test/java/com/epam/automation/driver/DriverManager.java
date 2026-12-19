package com.epam.automation.driver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.epam.automation.config.ConfigReader;

public class DriverManager {
public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
     
public static void setDriver(WebDriver driver) {
	tlDriver.set(driver);
	
}
public static void initializeDriver() {


	String browser = ConfigReader.getProperty("browser");
	WebDriver driver;
	
	if(browser.equalsIgnoreCase("chrome")) {
	driver = new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		driver = new EdgeDriver();
	}
	else {
		throw new IllegalArgumentException("Invalid browser name: " + browser);
	}
	
	setDriver(driver);
}

public static WebDriver getDriver() {
	return tlDriver.get();
}

public static void unload() {
	WebDriver driver = tlDriver.get();
	if(driver != null) {
		driver.quit();
		tlDriver.remove();
	}
}

	
}
