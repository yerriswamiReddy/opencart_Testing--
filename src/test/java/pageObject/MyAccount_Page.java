package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount_Page extends BasePage 
{

	public  MyAccount_Page(WebDriver driver) {
		 super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//h1[text()=\"My Account\"]")WebElement heading; 
	
	public boolean myAccount()
	{
		try
		{
			return (heading.isDisplayed());
		}
		catch (Exception e) {
			return false;
		}
		
	}

}
