package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends BasePage1 {

	
	public Loginpage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//input[@id='email']")
	WebElement txtEmail;
	@FindBy(xpath="//input[@placeholder='Enter your password']")
	WebElement txtPassword;
	@FindBy(xpath="//button[@type='submit']")
	WebElement btnSumbit;
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	public void setPassword(String password) {
	txtPassword.sendKeys(password);
		
	}
	public void clickSubmit() {
		btnSumbit.click();
		
	}
}
