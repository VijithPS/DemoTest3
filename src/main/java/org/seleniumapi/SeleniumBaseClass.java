package org.seleniumapi;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumBaseClass implements Seleniumfunctions {
	public WebDriver driver=null;
	WebDriverWait wait=null;
	int waittime = 10;
	Actions act=null;
	Select slt=null;

	@Override
	public void browserSetUp(String browsertype, String url) {
		switch (browsertype.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Browser type is not defined chrome is taken as default");
			break;
		}
		driver.get(url);
		driver.manage().window().maximize();
		wait=new WebDriverWait(driver,Duration.ofSeconds(waittime));
	}

	@Override
	public WebElement element(String type, String Value) {
		try {
			  wait = new WebDriverWait(driver, Duration.ofSeconds(waittime));
			switch (type.toLowerCase()) {
			case "id":
				return driver.findElement(By.id(Value));
			case "name":
				return driver.findElement(By.name(Value));
			case "classname":
			case "class":
				return driver.findElement(By.className(Value));
			case "xpath":
				return driver.findElement(By.xpath(Value));	
			case "cssselector":
				return driver.findElement(By.cssSelector(Value));
			default:
				throw new IllegalArgumentException("Invalid locator type: " + type);
			}
		} catch (NoSuchElementException e) {
			System.err.println("Element not found using " + type + ": " + Value);
		} catch (IllegalArgumentException e) {
			System.err.println("Invalid locator type provided: " + type);
		} catch (Exception e) {
			System.err.println("Unexpected error occurred while locating element: " + e.getMessage());
		}
		return null;
	}

	@Override
	public void quit() {
		driver.quit();		
	}

	@Override
	public void close() {
		driver.close();
	}

	@Override
	public void type(WebElement ele, String keys) {
		ele.sendKeys(keys);
	}

	@Override
	public void click(WebElement ele) {
		try {
			wait = new WebDriverWait(driver, Duration.ofSeconds(waittime));
		    wait.until(ExpectedConditions.elementToBeClickable(ele));
		    act = new Actions(driver);
		    act.moveToElement(ele).perform();
		    ele.click();
		} catch (NullPointerException e) {
			System.out.println("WebElemnet was not found : "+e.getMessage());
		}
	}

	@Override
	public void selecttext(WebElement ele, String text) {
		slt =new Select(ele);
		slt.selectByVisibleText(text);
	}

	@Override
	public void selectIndex(WebElement ele, int i) {
		slt =new Select(ele);
		slt.selectByIndex(i);
	}

	@Override
	public void selectvalue(WebElement ele, String value) {
		slt =new Select(ele);
		slt.selectByValue(value);
	}

	@Override
	public void getString() {
		// TODO Auto-generated method stub

	}

	@Override
	public void getText(WebElement ele) {
		
	}

}
