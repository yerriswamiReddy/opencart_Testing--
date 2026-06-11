package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.Home_Page;
import pageObject.Regester_Page;

public class TestCase_Account_regestion extends Base
{
	  
	     @Test(groups={"Regression","Master"})
         public void accountcreation() throws InterruptedException
         {
	    	 logger.info("Test started");
	    	 Home_Page hp=new Home_Page(driver);
	    	 hp.clickAccount();
	    	 hp.clickRegester();
	    	 Regester_Page rp=new Regester_Page(driver);
	    	 //rp.setName("hello");
	    	 rp.setFirstname("hi");
	    	 rp.setLastname("bye");
	    	 rp.setemail("hiee@email.com");
	    	 //rp.setcountry("India");
	    	 rp.setpassword("hellohru");
	         WebElement checkbox = driver.findElement(By.name("agree"));

	    	 JavascriptExecutor js = (JavascriptExecutor) driver;
	         js.executeScript("arguments[0].scrollIntoView(true);", checkbox);

	         // Toggle safely
	         if(!checkbox.isSelected())
	         {
	             js.executeScript("arguments[0].click();", checkbox);
	             System.out.println("Checkbox ON ✅");
	         }
	   
	    	 Thread.sleep(2000);
	    	 rp.bClick();
	    	 logger.info("Account created successfully");
         }
}
