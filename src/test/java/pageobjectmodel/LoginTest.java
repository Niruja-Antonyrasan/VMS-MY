package pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
 WebDriver driver;
	@BeforeTest
	
	void setup() {
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.1.100:3001");
		driver.manage().window().maximize();
	
		//Assert.assertEquals(driver.getTitle(),"VMS");
		//Assert.assertEquals(driver.getCurrentUrl(), "http://192.168.1.100:3001");

		}
	@Test
	void testLogin() {
		LoginPOM lp= new LoginPOM(driver);
		lp.setUsername("nirujaantonyrasan28@gmail.com");
		lp.setpassword("7SohOm9TmW");
		lp.clickSubmit();
		
		
		
	}
	@AfterClass
	void teardown() {
		driver.quit();
	}
	
	
	}

