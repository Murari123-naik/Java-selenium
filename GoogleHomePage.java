package WebTestng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class GoogleHomePage {
	
	
	    WebDriver driver;
		static ExtentReports extent;
		static ExtentTest test;
		
	
	@BeforeSuite
	public  void extendreport() {
		ExtentSparkReporter  spark = new ExtentSparkReporter ("./extendreports");
		 extent = new ExtentReports();
		 extent.attachReporter(spark);
	}
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();	
		
	}
	@Test
	public void googletittle() {
		
		test=extent.createTest("Create First Test Case");
		
		driver.get("https://www.google.com/");
		
		String actualTitle = driver.getTitle();
        String expectedTitle = "Google";

        if (actualTitle.equals(expectedTitle)) {
            test.pass("Title matched: " + actualTitle);
        } else {
            test.fail("Title did not match. Expected: " + expectedTitle + ", but got: " + actualTitle);
        }
        
        test.pass("Passed successfully");
        
        
		
		
	}
	@AfterMethod
	public void closereport() {
		if (driver != null) {
            driver.quit();
        }
	}
	@AfterSuite
	
	public void flushreports() {
		if (extent != null) {
            extent.flush();
        }
	}

}
