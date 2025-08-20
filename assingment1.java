package WebTestng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class assingment1 {
	
	@BeforeSuite
	public static void beforesuite() {
		System.out.println("before suite");
	}
	
    @BeforeTest
	public static void beforetest() {
		System.out.println("before test");
	}
	@BeforeClass
	public static void bforeclass() {
		System.out.println("Before class");
	}
	
	
	@BeforeMethod
    public static void beforemthod() {
		
		System.out.println("Before Method");
		
	}
	@Test
	public static void testcase1() {
		
		System.out.println("Hello world");
		
	}
	@Test
	public static void testcase2() {
		System.out.println("Hello welcome");
	}
	@AfterMethod
    public static void Atermthod() {
		
		System.out.println("After Method");
		
	}
	@AfterClass
	public static void aterclass() {
		System.out.println("Afetr class");
	}
	
	public static void aftertest() {
		System.out.println("After test");
	}
	@AfterSuite
	public static void aftersuite() {
		System.out.println("after suite");
	}
	
	
}
