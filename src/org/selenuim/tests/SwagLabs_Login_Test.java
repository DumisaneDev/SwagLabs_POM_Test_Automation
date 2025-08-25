package org.selenuim.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.selenuim.pages.HomePage;
import org.selenuim.pages.LoginPage;

public class SwagLabs_Login_Test {
	private static final WebDriver browser = new ChromeDriver();
	private static final LoginPage loginRepo = new LoginPage(browser);
	private static final HomePage homeRepo = new HomePage(browser);
	
	public static void main(String[] args) throws InterruptedException {
		browser.get("https://www.saucedemo.com/v1/");
		System.out.println("Test Steps                                    | Pass/Fail \n----------------------------------------------------------------------");
		System.out.printf("Successfully navigate to swagLabs login page: %s%n", loginRepo.validateSwagLabsPage() ? "Pass" : "Fail");
		
		loginRepo.loginToSwagLabs("standard_user", "secret_sauce");
		System.out.printf("Successfully login to the swagLabs product page: %s", homeRepo.isProductPage() ? "Pass" : "Fail");

		Thread.sleep(3000);
		browser.quit();
	}
}