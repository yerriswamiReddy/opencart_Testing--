package pageObject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Page_Login extends BasePage
{

	public Page_Login(WebDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	//WebElements
	@FindBy (xpath="(//a[@data-bs-toggle=\"dropdown\"])[2]") WebElement Account;
	@FindBy (xpath="(//a[text()='Login'])[1]")WebElement Login;
	public void clickAcount()
	{
		Account.click();
	}
	public void clickLogin()
	{
		Login.click();
	}
	

}
