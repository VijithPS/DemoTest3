package org.runner;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;



public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	//declaring web elements for login page
	@FindBy(id="username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath="//input[@class='login_button']")
	private WebElement loginButton;
	
	@FindBy(xpath="//a[contains(text(),'Logout')]")
	private WebElement usernameshow;
	

	String usernameValue="vijithviji";
	String passwordValue="U3X2RG";
	
	
	public void login() throws InterruptedException {
		
		username.sendKeys(usernameValue);
		password.sendKeys(passwordValue);
		loginButton.click();
		//put wait if needed
		Thread.sleep(5);
		//get the login success text
		String actualMessage=usernameshow.getText().trim();
		System.out.println(actualMessage);
		String expectedMessage="Logout";
		
		
		//ASSERTION- check the expected output came or not
		Assert.assertEquals(actualMessage, expectedMessage,"login not succesfull");

		
	}
	
	/*
	 * public void enterRoomDetails() { WebElement location =
	 * element("xpath","//select[@name='location']");
	 * selecttext(location,"Brisbane"); WebElement hotel =
	 * element("xpath","//select[@name='hotels']");
	 * selecttext(hotel,"Hotel Sunshine"); WebElement roomType =
	 * element("xpath","//select[@name='room_type']"); selecttext(roomType,
	 * "Double"); WebElement roomNum =
	 * element("xpath","//select[@name='room_nos']"); selectvalue(roomNum,"2");
	 * WebElement datein = element("xpath","//input[@name='datepick_in']");
	 * type(datein, "04/08/2025"); WebElement dateout =
	 * element("xpath","//input[@name='datepick_out']"); type(dateout,
	 * "06/08/2025"); WebElement adults =
	 * element("xpath","//select[@name='adult_room']"); selectvalue(adults,"2");
	 * WebElement child = element("xpath","//select[@name='child_room']");
	 * selectvalue(child,"0"); WebElement search =
	 * element("xpath","//input[@value=\"Search\"]"); click(search); }
	 * 
	 * public void confirmation() { WebElement checkbox =
	 * element("xpath","//input[@type=\'radio\']"); click(checkbox); WebElement
	 * ctnue = element("xpath","//input[@name=\'continue\']"); click(ctnue); }
	 * 
	 * public void details() { WebElement firstName=
	 * element("xpath","//input[@name=\"first_name\"]"); type(firstName,"vijith");
	 * WebElement lastName= element("xpath","//input[@name=\"last_name\"]");
	 * type(lastName,"sengottaian"); WebElement address =
	 * element("xpath","//textarea[@name=\"address\"]");
	 * type(address,"no 3, anna street, Anna nagar, Chennai, 600077"); WebElement
	 * ccnum = element("xpath","//input[@name=\"cc_num\"]");
	 * type(ccnum,"7564134596859567"); WebElement cctype =
	 * element("xpath","//select[@name=\"cc_type\"]"); selecttext(cctype,"VISA");
	 * WebElement ccexpmon = element("xpath","//select[@name=\"cc_exp_month\"]");
	 * selecttext(ccexpmon,"June"); WebElement ccexpyear =
	 * element("xpath","//select[@name=\"cc_exp_year\"]");
	 * selecttext(ccexpyear,"2026"); WebElement ccCvv =
	 * element("xpath","//input[@name=\"cc_cvv\"]"); type(ccCvv,"786"); WebElement
	 * booknow = element("xpath","//input[@name=\"book_now\"]"); click(booknow); }
	 */
}


