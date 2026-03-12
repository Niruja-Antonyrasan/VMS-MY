package newtestvms;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import BaseTest.AdminBaseTest;
import BaseTest.Basetest;

public class OrganizationCreation extends Basetest  {
	@Test
 public void login() throws InterruptedException
 {
		
		
		login("admin@gmail.com","admin123");
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	
	 //driver.findElement(By.xpath("//button[contains(@class,'px-5 py-3.5 text-sm bg-brand-500 text-white shadow-theme-xs hover:bg-brand-600 disabled:bg-brand-300')]"));
	 
	 
//	 driver.findElement(By.xpath("//div[1]/div/div[2]/div[1]/button")).click();
	// driver.findElement(By.xpath("//div[@class=\"flex flex-row justify-end items-center \"]//button")).click();
	driver.findElement(By.xpath("//button[normalize-space()='Create Organization']")).click();
// wait.until(ExpectedConditions.visibilityOfElementLocated(
	 
//             By.xpath("//input[@placeholder='Enter organization name']"))).sendKeys("Niru Org");
	 driver.findElement(By.xpath("//input[@id='organizationName']")).sendKeys("Niru org");
	 driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Niru");
	 driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Antonyrasan");
	 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nirushniru90@gmail.com");
	 driver.findElement(By.xpath("//input[@id='contactNumber']")).sendKeys("0777777");
	 driver.findElement(By.xpath("//textarea[@id='address']")).sendKeys("Kokuvil West, Jaffna");
	 By fileupload= By.xpath("//input[@type=\"file\"]");
		wait.until(ExpectedConditions.presenceOfElementLocated(fileupload));
		String file = "C:\\Users\\sgic\\eclipse-workspace\\VMSproject\\TestData\\baby.jpg";
	    driver.findElement(fileupload).sendKeys(file);

//     JavascriptExecutor js = (JavascriptExecutor) driver;
// js.executeScript("window.scrollBy(0, -500)");
// Thread.sleep(2000);
	 
	 
    driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
    By validation=By.xpath("//div[@role='status']");
    wait.until(ExpectedConditions.visibilityOfElementLocated(validation));
    System.out.println(driver.findElement(validation).getText());
    
    
 }
}
