package org.runner;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestPage {
	WebDriver driver;
	LoginPage loginPage;

	@BeforeClass
	public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		loginPage = new LoginPage(driver);
	}

	@Test
	public void bookRoom() throws InterruptedException {
		loginPage.login();

	}

}
