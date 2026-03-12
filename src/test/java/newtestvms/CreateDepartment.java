package newtestvms;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import BaseTest.Basetest;

public class CreateDepartment extends  Basetest {

	@Test
	public void department() {
//		WebDriver driver;
//		driver= new ChromeDriver();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().window().maximize();
//		driver.get("http://192.168.1.100:3001/");
//		
//		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nirujaantonyrasan28@gmail.com");
//		 driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("7SohOm9TmW");
//		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 
		driver.findElement(By.xpath("//span[normalize-space()='Department']")).click();
		
		//String name=RandomStringUtils.randomAlphabetic(3);
     
		driver.findElement(By.xpath("//button[contains(@class,'px-5 py-3.5 text-sm bg-brand-500 text-white shadow-theme-xs hover:bg-brand-600 disabled:bg-brand-300')]")).click();
	    driver.findElement(By.xpath("//input[@id='departmentName']")).sendKeys("Finance");
	    driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys("Financial management");
	    driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
	    
	 
	    	
	    	driver.quit();
	    }
	    
	    // delete department
	   // driver.findElement(By.xpath("//button[@class='ant-btn css-dev-only-do-not-override-mc1tut ant-btn-default ant-btn-dangerous ant-btn-color-dangerous ant-btn-variant-outlined ant-btn-sm ant-btn-icon-only']")).click();
	  //  driver.findElement(By.xpath("//span[normalize-space()='Yes']")).click();
	    
	    // Edit department
//	    driver.findElement(By.xpath("//span[@aria-label='edit']//*[name()='svg']")).click();
//	    driver.findElement(By.xpath("//input[@id='departmentName']")).sendKeys("hr");
//	    driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
//	    
	    
		
	 // driver.quit();
	    
	    
	    
	    
	
	
	

	}


