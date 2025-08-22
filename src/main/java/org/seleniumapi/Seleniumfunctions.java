package org.seleniumapi;

import org.openqa.selenium.WebElement;

public interface Seleniumfunctions {
	
	public void browserSetUp(String browsertype, String url);
	
	public WebElement element(String type, String Value);
	
	public void quit();
	
	public void close();
	
	public void type(WebElement element,String keys);
	
	public void click(WebElement element);
	
	public void selecttext(WebElement element,String text);
	
	public void selectIndex(WebElement element,int i);
	
	public void selectvalue(WebElement element,String value);
	
	public void getString();
	
	public void getText(WebElement ele);
}
