package WebTestng;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import junit.framework.Assert;

public class softasserts {
	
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
            SoftAssert asserts= new SoftAssert();
			
			asserts.assertFalse(false);
			System.out.println("Test Case 2");
			asserts.assertAll();
			
			
			asserts.assertEquals(false, false);
			System.out.println("Test Case 2");
			asserts.assertAll();
			
		}
		
		@Test(priority=0, description="test2")
		public void testcase2() {
			
			SoftAssert asserts= new SoftAssert();
			
			asserts.assertTrue(true);
			System.out.println("Test Case 2");
			asserts.assertAll();
			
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
