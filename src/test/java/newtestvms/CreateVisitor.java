package newtestvms;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import BaseTest.Basetest;


public class CreateVisitor extends  Basetest {

	@Test
	public void login()  {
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
		 
		driver.findElement(By.xpath("//span[normalize-space()='Visitor Log']")).click();
		
	
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(500, 0)");
//		
//		String Name = RandomStringUtils.randomAlphabetic(4);
//		String Name2= RandomStringUtils.randomAlphabetic(2);
//		String Number=RandomStringUtils.randomNumeric(10);
//		String Email=Name+"@"+"gmail.com";
	
//		
		driver.findElement(By.xpath("//button[contains(@class,'px-5 py-3.5 text-sm bg-brand-500 text-white shadow-theme-xs hover:bg-brand-600 disabled:bg-brand-300')]")).click();
	    driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("kani");
	    driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("j");
	    driver.findElement(By.xpath("//input[@id='email']")).sendKeys("kanistanffna@gmail.com");
	    driver.findElement(By.xpath("//input[@id='contactNumber']")).sendKeys("078710739");
	    driver.findElement(By.xpath("//textarea[@id='purposeDetails']")).sendKeys("nothing");
	    driver.findElement(By.id("departmentAccesses")).click();
//	    driver.findElement(By.xpath("//div[@class='ant-select-selector']")).click();
	    driver.findElement(By.xpath("//div[@class='ant-select-item-option-content']")).click();
	    
	    By fileupload= By.xpath("//input[@type=\"file\"]");
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.cssSelector(".ant-spin-container.ant-spin-blur")));

		//wait.until(ExpectedConditions.presenceOfElementLocated(fileupload));
		String file = "C:\\Users\\sgic\\eclipse-workspace\\VMSproject\\TestData\\sarbet.jpg";
	    driver.findElement(fileupload).sendKeys(file);
	    
	    driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	    
	    //String generatedstring = RandomStringUtils.randomAlphabetic(4);
	    
		//System.out.println(generatedstring);
		
		
	    //driver.findElement(By.xpath("//div[@class='ant-select-item-option-content']")).click();*/
	    
	    
	    // delete visitor
//		WebElement ele=driver.findElement(By.xpath("//table//tr[11]//span[@aria-label=\"delete\"]"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView();", ele);
//		//System.out.println(js.executeScript(p));
//		ele.click();
//		
//		//driver.findElement(By.xpath("//button[@class=\"ant-btn css-dev-only-do-not-override-mc1tut ant-btn-primary ant-btn-color-primary ant-btn-variant-solid ant-btn-sm\"]")).click();
//		driver.findElement(By.xpath("//span[normalize-space()='Yes']")).click();
//		
		driver.quit();
		
	
	}
}
