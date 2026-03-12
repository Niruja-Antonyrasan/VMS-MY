package TestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.BasePage1;
import pageObjects.Loginpage;
import testBase.CreateDesignationPage;

public class TC_Create_Designation {
public	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.1.100:3001/");
		driver.manage().window().maximize();
	}
	
	

    @AfterClass
	public void teardown() {
		driver.quit();
	}
	@Test
	public void createDesignation() {
		
	Loginpage lp= new Loginpage(driver);
	lp.setEmail("nirushniru90@gmail.com");
	lp.setPassword("vDbJT+PwgA");
	lp.clickSubmit();
	
	CreateDesignationPage cd = new CreateDesignationPage(driver);
	
		cd.setDropdown();
		cd.setDesignationbutton();
		cd.setCreate();
		cd.setName("bcd");
		cd.setDepartment();
		cd.setDepselect();
		cd.setDiscription("nothing");
		cd.setClickCreate();
	String confmsg	=cd.getConfirmationMsg();
	Assert.assertEquals(confmsg, "Designation created successfully!");
 }
}
