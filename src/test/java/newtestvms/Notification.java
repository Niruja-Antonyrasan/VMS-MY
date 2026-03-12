package newtestvms;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseTest.Basetest;

public class Notification extends Basetest{
@Test
	public void notification() {
		
		login("nirujaantonyrasan28@gmail.com","7SohOm9TmW");
		driver.findElement(By.xpath("//span[normalize-space()='Notifications']")).click();
		
		//filter by status
		driver.findElement(By.xpath("//input[@id='rc_select_5']")).click();
		
		
		
		
	}
	
}
