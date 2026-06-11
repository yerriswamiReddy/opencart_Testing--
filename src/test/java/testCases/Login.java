package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.Page_Login;
import pageObject.Enter_Login_Credentionals;
import pageObject.MyAccount_Page;

public class Login extends Base 
{
	
     @Test(groups={"Sanity","Master"})
     public void loginAccount()
     {
    	 logger.info("** imastarting **");
    	Page_Login l=new Page_Login(driver);
    	 l.clickAcount();
    	 l.clickLogin();
    	 Enter_Login_Credentionals Lc=new Enter_Login_Credentionals(driver);
    	 Lc.inputEmail("hi@email.com");
    	 Lc.inputPassword("hellohru");
    	 Lc.loginButton();
    	 logger.info("** Ended **");
    	 /*MyAccount_Page Ac=new MyAccount_Page(driver);
    	 boolean Target=Ac.myAccount();
    	 
    	 Assert.assertEquals(Target, true,"Login failed");*/
     }

}
