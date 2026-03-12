package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM  {

	
	WebDriver driver;
	//Constructor
	public LoginPOM(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	// Locator

//By txt_username= By.xpath("//input[@id='email']");
//By txt_password= By.xpath("//input[@placeholder='Enter your password']");
//By btn_submit=By.xpath("//span[normalize-space()='Sign in']");
	@FindBy(xpath="//input[@id='email']") 
	WebElement txt_username;
	@FindBy(xpath="//input[@placeholder='Enter your password']") 
	WebElement txt_password;
	@FindBy(xpath="//span[normalize-space()='Sign in']") 
	WebElement  btn_submit;
	

	//action method 
public void setUsername(String username) {
	//driver.findElement(txt_username).sendKeys(username);
	 txt_username.sendKeys(username);
}
public void setpassword(String pw) {
	txt_password.sendKeys(pw);
}
public void clickSubmit() {
	btn_submit.click();
}
}
