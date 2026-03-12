package newtestvms;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.Basetest;

public class Create_Designation extends Basetest {

	@Test
	public void create() {

		login("nirujaantonyrasan28@gmail.com","7SohOm9TmW");
		driver.findElement(By.xpath("//li[4]//button[1]//*[name()='svg']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Designation']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Create Designation']")).click();

		driver.findElement(By.xpath("//input[@id='designation_name']")).sendKeys("MP");
		driver.findElement(By.xpath("//div[@class='ant-select-selector']")).click();
		driver.findElement(By.xpath("//div[@class='ant-select-item-option-content']")).click();
		// driver.findElement(By.xpath("//div[contains(text(),'HR')]")).click();
		driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys("hi, hello");
		driver.findElement(By.xpath("//span[normalize-space()='Create']")).click();


	}

	@Test
	public void gjdgh()
	{
		driver.get("https://www.google.com/");
	}
	
	
}
