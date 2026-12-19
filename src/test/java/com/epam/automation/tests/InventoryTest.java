package com.epam.automation.tests;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.epam.automation.driver.DriverManager;
import com.epam.automation.pages.InventoryPage;

public class InventoryTest extends LoggedInBAseTest {
	@Test
	public void titleCheck() {
		InventoryPage invent=new InventoryPage(DriverManager.getDriver());
		String title=invent.getProductTitle();
		Assert.assertEquals(title,"Products");
		
	}
	@Test
	public void productTitles(){
		InventoryPage invent=new InventoryPage(DriverManager.getDriver());
		List<String> list=invent.productNames();
	    Assert.assertFalse(list.isEmpty());
	    Assert.assertEquals(list.size(), 6);
		
	}
	@Test
	public void productavailable() {
		InventoryPage invent=new InventoryPage(DriverManager.getDriver());
		List<String> list=invent.productNames();
		for(String pname:list) {
			Assert.assertFalse(pname.isEmpty());
		}
		
	}
	@Test
	public void sortedProducts() {
		InventoryPage invent=new InventoryPage(DriverManager.getDriver());
		List<String> actualList=invent.productNames();
		List<String> sortedList = new ArrayList<>(actualList);
		sortedList.sort(String::compareToIgnoreCase);
		Assert.assertEquals(actualList, sortedList,
	            "Products are not displayed in sorted order");
		
	}
	
	@Test
	public void validateProductPrices() {
		InventoryPage invent=new InventoryPage(DriverManager.getDriver());
		List<String> prices=invent.getProductPrices();
		for(String price:prices) {
			price=price.replace("$", "");
			double newprice=Double.parseDouble(price);
			Assert.assertTrue(newprice>0,"price is not greater than 0");
		}
		Assert.assertEquals(prices.size(), 6,"price size is not equal to 6");
		
	}
	
@Test
public void addToCart() {
	InventoryPage invent=new InventoryPage(DriverManager.getDriver());
	invent.addToCart("Sauce Labs Backpack");
	Assert.assertEquals(invent.getBadgeCount(), 1,"shopping badge count is not equal to 1");
}
@Test
public void removeFromCart() {
	InventoryPage invent=new InventoryPage(DriverManager.getDriver());
	invent.addToCart("Sauce Labs Backpack");
	invent.removeFromCart("Sauce Labs Backpack");
	Assert.assertEquals(invent.getBadgeCount(), 0,"shopping badge count is not equal to 0");
}
@Test
public void ztoASort() {
	InventoryPage invent=new InventoryPage(DriverManager.getDriver());
	List<String> actual=invent.productNames();
	List<String> reversesorted=new ArrayList<>(actual);
	reversesorted.sort(Comparator.reverseOrder());
	Assert.assertEquals(reversesorted.get(1), "Test.allTheThings() T-Shirt (Red)");
	
}
@Test
public void priceSort() {
	InventoryPage invent=new InventoryPage(DriverManager.getDriver());
	List<String> prices=invent.getProductPrices();
	List<String> sortedprices=new ArrayList<>(prices);
	sortedprices.sort(String::compareToIgnoreCase);
	
	
}
@Test
public void reversepriceSort() {
    InventoryPage invent = new InventoryPage(DriverManager.getDriver());
    invent.selectSortOption("Price (low to high)");

    List<String> actualPrices = invent.getProductPrices();
    List<String> expectedPrices = new ArrayList<>(actualPrices);

    expectedPrices.sort(Comparator.comparingDouble(
        price -> Double.parseDouble(price.replace("$", "").trim())
    ));

    Assert.assertEquals(actualPrices, expectedPrices,
            "Products are not sorted by price from low to high");
}

public void AtoZsort() {
	 InventoryPage invent = new InventoryPage(DriverManager.getDriver());
	    invent.selectSortOption("Name (A to Z)");
	List<String> actualNames=invent.productNames();
	List<String> expectedNames=new ArrayList<>(actualNames);
	
	expectedNames.sort(String::compareToIgnoreCase);

	Assert.assertEquals(actualNames, expectedNames,
			"Products are not sorted by name from A to Z");
}

    

}
