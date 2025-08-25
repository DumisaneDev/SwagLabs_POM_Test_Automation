package org.selenuim.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	//Locators 
	By loc_btnAddToCart = By.xpath("//button[@class=\"btn_primary btn_inventory\"][1]");
	By loc_spnCartQuantity = By.xpath("//span[@class=\"fa-layers-counter shopping_cart_badge\"]");
	By loc_pageTitle = By.className("product_label");
	
	//Wait Mechanism
	private WebDriverWait wait;
	private WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver; 
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public boolean isProductPage() {
		WebElement productPageHeader =
				wait.until(ExpectedConditions.presenceOfElementLocated(loc_pageTitle));
		String ac_URL = driver.getCurrentUrl();
		return productPageHeader.getText().contentEquals("Products") && ac_URL.contentEquals("https://www.saucedemo.com/v1/inventory.html");	
	}
	
}
