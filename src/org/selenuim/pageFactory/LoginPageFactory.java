package org.selenuim.pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginPageFactory {
 //Locators
	@FindBy(id = "user-name")
	private WebElement txtUsername;
	
	@FindBy(name = "password")
	private WebElement txtPassword;
	
	@FindBy(id = "login-button")
	private WebElement btnLogin;
	
	@FindBy(className = "bot_column")
	private WebElement imgSwagbot;
	
	
	
	public LoginPageFactory(WebDriver browser) {
		AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(browser, 100);
		PageFactory.initElements(factory, this);
	}  
	
	public void LoginToSwagLabs(String strUsername, String strPassword) {
		txtUsername.sendKeys(strUsername);
		txtPassword.sendKeys(strPassword);
		btnLogin.click();
	}

}
