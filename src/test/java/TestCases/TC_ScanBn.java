package TestCases;

import org.testng.annotations.Test;

import BaseTest.Basetest;
import Page.HomePage;

public class TC_ScanBn extends Basetest{

	
	@Test
	public void test001()
	{
		HomePage HP=new HomePage(driver);
		HP.scanbn();
	}
	
	
}
