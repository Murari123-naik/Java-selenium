package Automation.Automation;
	
	import java.awt.event.WindowStateListener;
	import java.io.File;
	import java.io.IOException;
	import java.util.Set;
	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class windowhandiles {
	  public static void main(String[] args) throws IOException, InterruptedException {
		  
		  WebDriver driver=new ChromeDriver();
			driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
			driver.manage().window().maximize();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[text()='Selenium Practice']")).click();
			
			driver.findElement(By.xpath("//a[text()='Window Handles']")).click();
			Thread.sleep(5000);
			TakesScreenshot ts=(TakesScreenshot)driver;
			File src=ts.getScreenshotAs(OutputType.FILE);
			File op=new File("C:murari.png");
			FileUtils.copyFile(src, op);
			Thread.sleep(5000);
			
			
			WebElement openwindow=driver.findElement(By.xpath("//button[normalize-space(text())='Open New Window']"));
			
			JavascriptExecutor js= (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView();", openwindow);
			
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//button[normalize-space(text())='Open New Window']")).click();
			
			String Parentwindow=driver.getWindowHandle();
			Set<String> Allwindows=driver.getWindowHandles();
			
			for(String chaild:Allwindows) {
			if(!chaild.equalsIgnoreCase(Parentwindow)) {
			driver.switchTo().window(chaild);
			System.out.println(chaild);
			System.out.println("Window handiled successfully");
			}
			}
			Thread.sleep(5000);
			driver.findElement(By.xpath("(//select[@class=\"selectnav\"])[1]")).click();
			
		
			
	  }
	}

	

	
