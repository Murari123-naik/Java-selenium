package Automation.Automation;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class assignment1 {
	
	public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	
	
	 WebElement element = driver.findElement(By.xpath("enter the xpath here"));
	 JavascriptExecutor jse = (JavascriptExecutor)driver;
	 jse.executeScript("argurments[0].value='murari';",element);
	 
	 
	 TakesScreenshot ts = ((TakesScreenshot)driver);
	 File file=ts.getScreenshotAs(OutputType.FILE);
	 File src=new File("./murari");
	 FileUtils.copyFile(file, src);
	
	
	
	}
}
