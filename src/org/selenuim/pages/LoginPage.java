package org.selenuim.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	//Locators 
	By loc_txtUsername = By.id("user-name");
	By loc_txtPassword = By.name("password");
	By loc_btnLogin = By.id("login-button");
	By loc_imgSwagbot = By.className("bot_column");
	
	//a wait mechanism
	private final WebDriverWait wait;
	
	public LoginPage(WebDriver browser) {
		this.wait = new WebDriverWait(browser, Duration.ofSeconds(10));
	}
	
	public boolean validateSwagLabsPage() {
		WebElement imgSwagbot = wait.until(ExpectedConditions.presenceOfElementLocated(loc_imgSwagbot));
		return imgSwagbot != null;
	}
	
	public void enterUsername(String strUsername) {
		wait.until(ExpectedConditions.presenceOfElementLocated(loc_txtUsername)).sendKeys(strUsername);
	}
	
	public void enterPassword(String strPassword) {
		wait.until(ExpectedConditions.presenceOfElementLocated(loc_txtPassword)).sendKeys(strPassword);
	}
	
	public void clickLoginButton() {
		wait.until(ExpectedConditions.presenceOfElementLocated(loc_btnLogin)).click();
	}
	
	   /**

     * This POM method will be exposed in test case to log in in the application

        */
	public void loginToSwagLabs(String strUsername, String strPassword) {
		//enter Username
		this.enterUsername(strUsername);
		
		//enter Password
		this.enterPassword(strPassword);
		
		//click login button
		this.clickLoginButton();
	}
}
