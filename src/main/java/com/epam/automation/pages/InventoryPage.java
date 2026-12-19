package com.epam.automation.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.epam.automation.base.BasePage;

public class InventoryPage extends BasePage {
	
	public InventoryPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(id="react-burger-menu-btn")
	private WebElement menuButton;
	
	@FindBy(xpath="//span[@class=\"title\"]")
	private WebElement producttitle;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	private WebElement cartLink;
	
	@FindBy(xpath="//select[@aria-label=\"Sort products\"]")
	private WebElement sortDropdown;
	
	@FindBy(xpath="//div[@data-test=\"inventory-item-name\"]")
	private List<WebElement> productNameElements;
	
	@FindBy(xpath="//button[text()='Add to cart']")
	private List<WebElement> addToCart;
	
	@FindBy(xpath="//div[@data-test=\"inventory-item-price\"]")
	private List<WebElement> productPrices;
	
	@FindBy(xpath="//span[@data-test=\"shopping-cart-badge\"]")
	private WebElement shoppingBadge;
	
	@FindBy(xpath="//button[normalize-space(@class=\"btn btn_secondary btn_small btn_inventory \")]")
	private WebElement removeButton;
	
	

	public void menuButton() {
		click(menuButton);
	}
	
	public String getProductTitle() {
		return getText(producttitle);
	}
	
    public void clickCart() {
	click(cartLink);
}
    
    public void selectSortOption(String selected) {
    	Select select=new Select(sortDropdown);
    	select.selectByVisibleText(selected);
    
}
    
  public List<String> productNames() {
	 List<String> productNames=new ArrayList<>();
	 for(WebElement item:productNameElements) {
		 String productname=item.getText(); 
		 productNames.add(productname);
		 
	 }
	 return productNames;
 }
 
  public void addToCart(String pname) {
	 for(WebElement item:productNameElements) {
		 String productname=item.getText(); 
		 if(pname.equals(productname)) {
			 WebElement card=item.findElement(By.xpath("./ancestor::div[@class=\"inventory_item\"]"));
			 WebElement button=card.findElement(By.tagName("button"));
			 click(button);
			 break;
		 }
		 else {
			 System.out.println("not such element found");
		}
			 
		 }
	 }
  public List<String> getProductPrices(){
	 List<String > productPriceList=new ArrayList<>();
	 for(WebElement price:productPrices) {
		 String priceText=price.getText();
		 productPriceList.add(priceText);
		 
	 }
	 return productPriceList;
 }
   public int getBadgeCount() {
	List<WebElement> badgeElements=driver.findElements(By.xpath("//span[@data-test=\"shopping-cart-badge\"]"));
	if(badgeElements.isEmpty()) {
		return 0;
	}
	else {
		return Integer.parseInt(badgeElements.get(0).getText());
	}
   }
	  
   public void removeFromCart(String productname) {
	   for(WebElement item:productNameElements) {
		   String proname=item.getText();
		   if(productname.equals(proname)) {
			   WebElement card=item.findElement(By.xpath("./ancestor::div[@class=\"inventory_item\"]"));
			   WebElement button=card.findElement(By.xpath(".//button[normalize-space()='Remove']"));
			   click(button);
			   break;
			   
			   
		   }
	   }
   }
 
	 
 }
