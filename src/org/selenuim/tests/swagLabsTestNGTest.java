package org.selenuim.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.selenuim.pageFactory.LoginPageFactory;
import org.testng.annotations.AfterTest;

public class swagLabsTestNGTest {
	private final static String BASE_URL = "https://www.saucedemo.com/v1/";
	private static final WebDriver browser = new FirefoxDriver();
	private static final WebDriverWait wait = new WebDriverWait(browser, Duration.ofSeconds(10));
	private static final LoginPageFactory fac_Login = new LoginPageFactory(browser);
	
	@DataProvider(name="LoginCredentials")
	public String[][] loginDetails(){
		return new String[][] {
			{
				"standard_user", "secret_sauce"
			}
		};
	}
	
  @Test(dataProvider = "LoginCredentials")
  public void LoginToSwagLabsTest(String Username, String Password) {
	  fac_Login.LoginToSwagLabs(Username, Password);
	  
	  boolean isCorrectURL = browser.getCurrentUrl().contains("/inventory.html");
	  assertTrue(isCorrectURL);
  }
 
  @BeforeTest
  public void beforeTest() {
	  WebElement imgSwagLabsLogo;
	  browser.get(BASE_URL);
		
	  //Expected Condition: User should land on the swagLabs Login page, validated by the presence of a logo above empty user login fields and the title of the page.
		String expectedCondition = "Swag Labs";
	    String pageTitle = browser.getTitle();
					
		imgSwagLabsLogo = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class=\"login_logo\"]"))); 
		assertTrue(!imgSwagLabsLogo.isDisplayed() && expectedCondition.contentEquals(pageTitle));
  }

  @AfterTest
  public void afterTest() {
	  browser.quit();
  }

}
