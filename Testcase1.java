package WebTestng;


import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Testcase1 {
	
	//WebDriver driver = new ChromeDriver();
	@BeforeSuite
	public void Suite(){
		System.out.println("Before Suite");
	}
	@BeforeTest
	public void Test(){
		System.out.println("Before Test");
		
	}
	@BeforeClass
	public void class1(){
		System.out.println("Before Class");
	}
	@BeforeMethod
	public void method(){
		System.out.println("Before Method");
	}
	@Test(priority=1, description="test1")
	
	public void testcase_1(){
		System.out.println("Test case1");
		Assert.assertEquals(true, true);
		
	}
	
	@Test(priority=0, description="test2")
	public void testcase2() {
		System.out.println("Test Case 2");
		Assert.assertEquals(true, false);
	}
	@AfterMethod
	public void method1(){
		System.out.println("After Method");
	}
	@AfterClass
	public void class2(){
		System.out.println("After Class");
	}
	@AfterTest
	public void Test1(){
		System.out.println("After Test");
	}
	@AfterSuite
	public void Suite1(){
		System.out.println("After Suite");
	}
}
