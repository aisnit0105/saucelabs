package com.epam.automation.base;
import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	public void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}
    public String getText(WebElement element) {
    	return wait.until(ExpectedConditions.elementToBeClickable(element)).getText();
    }
    
    public void type(WebElement element,String value) {
    	 wait.until(ExpectedConditions.visibilityOf(element));
    	 element.clear();
    	 element.sendKeys(value);
    }
}