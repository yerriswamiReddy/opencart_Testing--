package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Enter_Login_Credentionals extends BasePage
{

	public Enter_Login_Credentionals(WebDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(id="input-email")WebElement email;
	@FindBy(id="input-password")WebElement password;
	@FindBy(xpath = "//button[text()=\"Login\"]")WebElement button;
	
	public void inputEmail(String Email)
	{
		email.sendKeys(Email);
	}
	public void inputPassword(String Password)
	{
		password.sendKeys(Password);
	}
	public void loginButton()
	{
		button.click();
	}

}
