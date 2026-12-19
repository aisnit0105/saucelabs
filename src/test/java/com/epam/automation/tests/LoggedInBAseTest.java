package com.epam.automation.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

import com.epam.automation.config.ConfigReader;
import com.epam.automation.driver.DriverManager;
import com.epam.automation.pages.LoginPage;

public class LoggedInBAseTest extends BaseTest{
	@BeforeMethod
	public void loginToApplication() {
		WebDriver driver=DriverManager.getDriver();
		LoginPage login=new LoginPage(driver);
		login.loginpage(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));
		
	}

}
