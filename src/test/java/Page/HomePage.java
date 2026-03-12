package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}

	
	
	By scanbutton=By.xpath("//button[contains(@class,'px-5 py-3.5 text-sm bg-brand-500 text-white shadow-theme-xs hover:bg-brand-600 disabled:bg-brand-300')]");
	
	//action method
	public void scanbn()
	{
		driver.findElement(scanbutton).click();
	}
	
	
	
}
