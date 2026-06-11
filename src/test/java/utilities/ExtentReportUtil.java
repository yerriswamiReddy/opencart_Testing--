
	package utilities;

	import java.io.File;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.util.Date;

	import org.openqa.selenium.*;
	import org.testng.ITestResult;

	import com.aventstack.extentreports.*;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentReportUtil {

	    public static ExtentReports extent;
	    public static ExtentTest test;

	    // Start Report
	    public static void startReport() {

	        String path = System.getProperty("user.dir") + "/reports/report.html";

	        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	        reporter.config().setReportName("Test Report");

	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	    }

	    // Start Test
	    public static void startTest(String testName) {
	        test = extent.createTest(testName);
	    }

	    // Screenshot
	    public static String captureScreenshot(WebDriver driver, String name) {

	        String time = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	        String path = System.getProperty("user.dir") + "/Screenshots/" + name + time + ".png";

	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	        try {
	            org.apache.commons.io.FileUtils.copyFile(src, new File(path));
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return path;
	    }

	    // Result Handling
	    public static void getResult(ITestResult result, WebDriver driver) throws IOException {

	        if (result.getStatus() == ITestResult.SUCCESS) {
	            test.pass("Test Passed");
	        }

	        else if (result.getStatus() == ITestResult.FAILURE) {
	            String path = captureScreenshot(driver, result.getName());
	            test.fail("Test Failed").addScreenCaptureFromPath(path);
	        }

	        else {
	            test.skip("Test Skipped");
	        }
	    }

	    // End Report
	    public static void endReport() {
	        extent.flush();
	    }
	}


