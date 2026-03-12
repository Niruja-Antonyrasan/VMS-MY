package newtestvms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Edit_Profile {
	@Test
	public void create()  {
WebDriver driver;

		ChromeOptions options= new ChromeOptions();
		options.setExperimentalOption("excludeSwitches", new String [] {"enable-automation"});
		driver= new ChromeDriver(options);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.1.100:3001/");
		driver.manage().window().maximize();
		
		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nirujaantonyrasan28@gmail.com");
		 driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("7SohOm9TmW");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		 driver.findElement(By.xpath("//img[@alt='User']")).click();
		 
		 
		 
		 driver.close();
	}
	

}
