package testCases;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utilities.ExtentReportUtil;

public class Base
{
    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws Exception
    {
        FileReader file = new FileReader("./src//test//resources//Config.properties");
        p = new Properties();
        p.load(file);

        logger = LogManager.getLogger(this.getClass());

        switch(br.toLowerCase())
        {
            case "chrome":

                if(os.equalsIgnoreCase("docker"))
                {
                    ChromeOptions options = new ChromeOptions();
                    driver = new RemoteWebDriver(
                        new URL("http://localhost:4444/wd/hub"), options);
                }
                else
                {
                    driver = new ChromeDriver();
                }
                break;

            case "edge":

                if(os.equalsIgnoreCase("docker"))
                {
                    EdgeOptions options = new EdgeOptions();
                    driver = new RemoteWebDriver(
                        new URL("http://localhost:4444/wd/hub"), options);
                }
                else
                {
                    driver = new EdgeDriver();
                }
                break;
        }

        if(os.equalsIgnoreCase("docker"))
        {
        	driver.get("http://10.218.142.91/opencart");;
        }
        else
        {
            driver.get("http://localhost/opencart");
        }

        driver.manage().window().maximize();
    }

    // ================= EXTENT =================

    @BeforeSuite(alwaysRun = true)
    public void startReport()
    {
        ExtentReportUtil.startReport();
    }

    @BeforeMethod(alwaysRun = true)
    public void startTest(Method method)
    {
        ExtentReportUtil.startTest(method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void getResult(ITestResult result) throws Exception
    {
        if(driver != null)
        {
            // ✅ FIXED METHOD CALL (ONLY 2 PARAMS)
            ExtentReportUtil.getResult(result, driver);
        }
    }

    @AfterSuite(alwaysRun = true)
    public void endReport()
    {
        ExtentReportUtil.endReport();

        String path = System.getProperty("user.dir") + "/reports/report.html";
        try {
            new ProcessBuilder("cmd", "/c", "start", "chrome", path).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}






/*--------------------------------------------------------
/*import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utilities.ExtentReportUtil;

public class Base
{
    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException
    {
        FileReader file = new FileReader(
            "./src//test//resources//Config.properties");
        p = new Properties();
        p.load(file);

        logger = LogManager.getLogger(this.getClass());
        switch(br.toLowerCase())
        {
            case "chrome": driver = new ChromeDriver(); break;
            case "edge":   driver = new EdgeDriver();   break;
        }

        driver.get("http://localhost/opencart");
        driver.manage().window().maximize();
    }

    public String captureScreen(String testName) {

        String timeStamp = new java.text.SimpleDateFormat("yyyyMMddHHmmss")
                .format(new java.util.Date());

        String path = System.getProperty("user.dir") + "/screenshots/"
                + testName + "_" + timeStamp + ".png";

        try {
            org.openqa.selenium.TakesScreenshot ts =
                (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File source = ts.getScreenshotAs(
                org.openqa.selenium.OutputType.FILE);
            java.io.File target = new java.io.File(path);
            org.apache.commons.io.FileUtils.copyFile(source, target);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return path;
    }

    // =================== EXTENT REPORT ===================

    // ✅ alwaysRun = true added
    @BeforeSuite(alwaysRun = true)
    public void startReport()
    {
        ExtentReportUtil.startReport();
    }

    // ✅ alwaysRun = true added
    @BeforeMethod(alwaysRun = true)
    public void startTest(Method method)
    {
        ExtentReportUtil.startTest(method.getName());
    }

    // ✅ alwaysRun = true added
    @AfterMethod(alwaysRun = true)
    public void getResult(ITestResult result) throws Exception
    {
        if(driver != null)
            ExtentReportUtil.getResult(result, driver);
    }

    // ✅ alwaysRun = true added
    @AfterSuite(alwaysRun = true)
    public void endReport()
    {
        ExtentReportUtil.endReport();

        String path = System.getProperty("user.dir")
                    + "/reports/report.html";
        try {
            new ProcessBuilder("cmd", "/c", "start", "chrome", path)
                .start();
            System.out.println("Report opened in Chrome!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Could not open: " + e.getMessage());
        }
    }
}*/