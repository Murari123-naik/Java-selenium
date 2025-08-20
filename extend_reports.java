package WebTestng;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extend_reports {
	
	public static void main(String[] args) throws InterruptedException {
		
        ExtentSparkReporter reporter = new ExtentSparkReporter("./extendreports");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        ExtentTest test = extent.createTest("My First Test");
        test.pass("Test passed successfully");
        test.fail("Test case fail");

        extent.flush();
    }
}

