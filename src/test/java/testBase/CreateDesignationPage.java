package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pageObjects.BasePage1;

public class CreateDesignationPage extends BasePage1{

	public CreateDesignationPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//li[4]//button[1]//*[name()='svg']") 
	WebElement dropdown;
	@FindBy(xpath="//a[normalize-space()='Designation']")
	WebElement btndesignation;
	@FindBy(xpath="//button[normalize-space()='Create Designation']")
	WebElement btncreate;
	@FindBy(xpath="//input[@id='designation_name']")
	WebElement name;
	@FindBy(xpath="//div[@class='ant-select-selector']")
	WebElement dep;
	@FindBy(xpath="//div[@class='ant-select-item-option-content']")
	WebElement depselect;
	@FindBy(xpath="//textarea[@id='description']")
	WebElement discription;
	@FindBy(xpath="//span[normalize-space()='Create']")
	WebElement create;
	@FindBy(xpath="//div[@role='status']")
	WebElement msgConfirmation;
	
	
	
	public void setDropdown() {
		dropdown.click();
	}
	public void setDesignationbutton() {
		btndesignation.click();
	}
	public void setCreate() {
		btncreate.click();
	}
	public void setName(String nme) {
		name.sendKeys(nme);
	}
	public void setDepartment() {
		dep.click();
	}
	public void setDepselect() {
		depselect.click();
	}
	public void setDiscription(String dis) {
		discription.sendKeys(dis);
		}
	public void setClickCreate() {
		create.click();}
	
	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
	} catch (Exception e) {
		return(e.getMessage());
		}
	}
	
}
