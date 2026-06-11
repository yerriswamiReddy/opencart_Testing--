package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Regester_Page extends BasePage
{
	
	public Regester_Page(WebDriver driver)
	{
		super(driver);
	}
	// WEbElements
	
	//@FindBy(id ="input-username") WebElement username;
	@FindBy(id="input-firstname") WebElement firstName;
	@FindBy(id="input-lastname") WebElement lastName;
	@FindBy(id="input-email") WebElement email;
	//@FindBy(id="input-country") WebElement country;
	@FindBy(id="input-password") WebElement password;
    @FindBy(xpath = "//button [text()='Continue']")WebElement button;
   // @FindBy(name ="agree")WebElement togel;
	// Action methods
	/*public void setName( String name)
	{
		username.sendKeys(name);
	}*/
	public void setFirstname(String fname)
	{
		firstName.sendKeys(fname);
	}
	public void setLastname(String lname)
	{
		lastName.sendKeys(lname);
	}
	public void setemail(String  Email)
	{
		email.sendKeys(Email);
	}
	/*public void setcountry(String Country)
	{
		country.sendKeys(Country);
	}*/
	public void setpassword(String Password)
	{
		password.sendKeys(Password);
	}
	
	public void bClick()
	{
		button.click();
	}
	/*public void togelBotton()
	{
		togel.click();
	}
	*/
}
