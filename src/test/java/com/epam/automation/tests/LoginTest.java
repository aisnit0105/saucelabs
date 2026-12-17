package com.epam.automation.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.epam.automation.pages.LoginPage;
import com.epam.automation.driver.DriverManager;

public class LoginTest extends BaseTest {
	
    @Test
	public void verifyApplicationLauch() {
    	System.out.println("Application title is:" + DriverManager.getDriver().getTitle());
    }
    
    @Test
	public void verifyValidLogin() {
    	LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    	loginPage.enterUsername("standard_user");
    	loginPage.enterPassword("secret_sauce");
    	loginPage.clickLoginButton();
    }
    
    @Test
    public void invalidLogin() {
		LoginPage loginPage = new LoginPage(DriverManager.getDriver());
		loginPage.enterUsername("invalid_user");
		loginPage.enterPassword("invalid_password");
		loginPage.clickLoginButton();
		String errorMessage = loginPage.getErrorMessage();
		Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service");
	}
    @Test
    public void titleofPgae() {
    	LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    	String title=loginPage.getTitle();
    	Assert.assertEquals(title,"Swag Labs");
    }
    
    @Test
    public void loginTile() {
    	LoginPage loginPage=new LoginPage(DriverManager.getDriver());
    	String logintext=loginPage.getLogintile();
    	Assert.assertEquals(logintext, "Login");
    }
    
    @Test
    public void dismiss() {
    	LoginPage loginPage=new LoginPage(DriverManager.getDriver());
    	loginPage.clickLoginButton();
    	Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    	loginPage.dismissError();
    	Assert.assertFalse(loginPage.isErrorMessageDisplayed());
    	
    	
    }
		
}
