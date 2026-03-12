package newtestvms;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Online_visitor {
	@Test
	public void login() {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("http://192.168.1.100:3001/Niruja/org/2/home");
	
	driver.findElement(By.xpath("//button[normalize-space()='Scan QR Or Click to Button']")).click();
	//driver.findElement(By.xpath("//span[@aria-label='upload']//*[name()='svg']")).click();
	
	 By fileupload= By.xpath("//input[@type='file']");
		
		String file = "C:\\Users\\sgic\\eclipse-workspace\\VMSproject\\TestData\\desert.jpg";
	    driver.findElement(fileupload).sendKeys(file);
	
	    driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Aaron");
	    driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Ainesh");
	    driver.findElement(By.xpath("//input[@id='email']")).sendKeys("aaron@gmail.com");
	    driver.findElement(By.xpath("//input[@id='contactNumber']")).sendKeys("0775497565");
	    driver.findElement(By.xpath("//input[@id='nic']")).sendKeys("19987845982");
	    driver.findElement(By.xpath("//textarea[@id='purposeDetails']")).sendKeys("Ondum illa");
	    
//	    ArrayList<String> n = new ArrayList<> ();
//	    n.add("Niru");
//	    n.add("HR");
//	    n.add("MANAGEMENT");
//	    driver.findElement(By.xpath("//div[@class='ant-select-selector']")).click();
//	    
//	    for (String dept : n);
//	    WebElement option = wait().until(
//		        ExpectedConditions.elementToBeClickable(
//	
//		        		By.xpath("")
//			            
//				        )
//				    );
//				    option.click();
//	    WebElement Multiselectdropdown = driver.findElement(By.id(file));
//	    Select dropdown= new Select ( Multiselectdropdown);
//	    
//	    dropdown.selectByValue("Niru");
//	    dropdown.selectByValue("HR");
//	    
//	    List<WebElement> elements = dropdown.getAllSelectedOptions();
//	       for (WebElement ele: elements) {
//	    	   
//	       }
//	    	   
	    
			driver.findElement(By.xpath("//div[@class='ant-select-selection-overflow']")).click();
			driver.findElement(By.xpath("//div[contains(text(),'Niru')]")).click();

			WebElement Calender=driver.findElement(By.xpath("//input[@id='checkInDateAndTime']"));
			Calender.sendKeys("2025-10-18 17:37:51");
			Calender.sendKeys(Keys.ENTER);
			
			driver.findElement(By.xpath("//span[normalize-space()='Create Appointment']")).click();
			
			driver.quit();
	
			
	}
    
}