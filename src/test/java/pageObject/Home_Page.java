package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Home_Page extends BasePage
{
   
	public Home_Page(WebDriver driver) 
	{
		super(driver);
		
	}
	// WebElement
	@FindBy(xpath = "//span[text()=\"My Account\"]") WebElement link;
	@FindBy(xpath="//a[text()=\"Register\"]") WebElement Regester;
    // Action methods
	public void clickAccount()
	{
		link.click();
	}
	public void clickRegester()
	{
		Regester.click();
	}
}
