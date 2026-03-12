package BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;

public class AdminBaseTest {

	protected WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.1.100:3001");		
	}
	
	@AfterClass
	public void teardrop()
	{
		driver.quit();
	}
	
	
	public void adminlogin()
	{
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("admin@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	public void userlogin()
	{
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nirujaantonyrasan28@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("7SohOm9TmW");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	
	
}
