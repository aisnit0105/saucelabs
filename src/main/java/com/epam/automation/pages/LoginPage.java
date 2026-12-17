package com.epam.automation.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.epam.automation.base.BasePage;


public class LoginPage extends BasePage{
	
	
	
	@FindBy(id="user-name")
	private WebElement username;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(xpath="//input[@id='login-button']")
	private WebElement loginButton;
	
	@FindBy(xpath="//h3[@data-test='error']")
	private WebElement errorMessage;
	
	@FindBy(xpath="//div[text()='Swag Labs']")
	private WebElement tiletext;
	
	@FindBy(xpath="//button[@aria-label='Dismiss error']")
	private WebElement dismissError;
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
		
	public void enterUsername(String user) {
		type(username, user);
	}
		
	 public void enterPassword(String pass) {
		 type(password, pass);
	 }
	 public void clickLoginButton() {
		 click(loginButton);
	 }
	 
	 public void loginpage(String username,String password) {
		 enterUsername(username);
		 enterPassword(password);
		 clickLoginButton();
	 }
		 
	 public String getErrorMessage() {
		 return getText(errorMessage);
	 }
	 
	 public String getTitle() {
		 return getText(tiletext);
	 }
	 
	 public String getLogintile() {
		 return loginButton.getDomAttribute("value");
	 }
	 public void dismissError() {
		 wait.until(ExpectedConditions.visibilityOf(errorMessage));
		 wait.until(ExpectedConditions.elementToBeClickable(errorMessage)).click();
	 }
	 public boolean isErrorMessageDisplayed() {
		 return wait.until(ExpectedConditions.visibilityOf(errorMessage)).isDisplayed();
	 }
	
	}
	
