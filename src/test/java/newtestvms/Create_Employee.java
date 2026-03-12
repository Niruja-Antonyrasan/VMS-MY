package newtestvms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Create_Employee {
	@Test
	public void create () throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.1.100:3001/");
		driver.manage().window().maximize();
		
		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nirujaantonyrasan28@gmail.com");
		 driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("7SohOm9TmW");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 
		 driver.findElement(By.xpath("//li[4]//button[1]//*[name()='svg']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Employee']")).click();
		 driver.findElement(By.xpath("//button[normalize-space()='Create Employee']")).click();
		 
		 driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Caillin");
		 driver.findElement(By.xpath(" //input[@id='lastName']")).sendKeys("Haneesh");
		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Caillin@gmail.com");
		 driver.findElement(By.xpath("//input[@id='contactNumber']")).sendKeys("3");
		 driver.findElement(By.xpath("//div[@class='ant-picker-input']")).click();
		     
		 WebElement calender=driver.findElement(By.xpath("//input[@id='hireDate']"));
		 calender.sendKeys("2025-09-03");
		 calender.sendKeys(Keys.ENTER);
		// Thread.sleep(2000);
		 String a ="FINANCE";
//		 String b="afd";
//		 System.out.println(a+b);
		 driver.findElement(By.xpath("//input[@id='departmentId']")).click();
		 driver.findElement(By.xpath("//div[text()='"+a+"']")).click();
//	 driver.findElement(By.xpath("//span[@title='PM']")).click();
//	 driver.findElement(By.xpath("//div[@class='ant-select-selection-overflow']")).click();
		 String b = "MP";
		 driver.findElement(By.xpath("//input[@id='departmentDesignationId']")).click();
		 driver.findElement(By.xpath("//div[text()='"+b+"']")).click();	
		 
		 
		 String n = "NIRU DEPARTMENT";
//		 driver.findElement(By.xpath("//div[@class='ant-select-selection-overflow']")).click();
		 driver.findElement(By.id("departmentAccess_id")).click();
//         driver.findElement(By.xpath("//span[@class='ant-select-selection-item-content']")).click();
		 //..parent
		 driver.findElement(By.xpath("//div[@id='departmentAccess_id_list']/..//div[text()='"+n+"']")).click();
		 
//		 String[] values = {"FINANCE", "DEPARTMENT 2"};
//
//		 for (String val : values) {
//		     driver.findElement(By.xpath("//div[text()='" + val + "']")).click();

		 


//		 String i ="FINANCE";
//		 driver.findElement(By.xpath("//input[@id='departmentId']")).click();
//		 driver.findElement(By.xpath("//div[@id='departmentAccess_id_list']/..//div[text()='"+i+"']")).click();
	 
		 By fileupload= By.xpath("//input[@type='file']");
			wait.until(ExpectedConditions.presenceOfElementLocated(fileupload));
			String file = "C:\\Users\\sgic\\eclipse-workspace\\VMSproject\\TestData\\desert.jpg";
		    driver.findElement(fileupload).sendKeys(file);

		 driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
//		 
		 
//		 driver.findElement(By.xpath("//input[@aria-controls=\"departmentId_list\"]")).click();
//		 List<WebElement> Options= driver.findElements(By.xpath("//div[@class=\"ant-select-item ant-select-item-option\"]"));
//		 System.out.println(Options);
//		 String valueToSelect="NIRU DEPARTMENT";
//		 for (WebElement option : Options) {
//				if (option.getText().trim().equalsIgnoreCase(valueToSelect)) {
//	                option.click();
//	                break;
	            
	        
		 
//		 driver.findElement(By.xpath("//input[@id='departmentDesignationId']")).click();
//		 driver.findElement(By.xpath("//div[contains(text(),'MP')]")).click();
		// driver.findElement(By.xpath("//span[normalize-space()='Submit']")).click();
		
		
		 
		 
	}
}
