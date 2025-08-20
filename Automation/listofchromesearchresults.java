package Automation.Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class listofchromesearchresults {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@title=\"Search\"]")).sendKeys("Mobiles");
		
		Thread.sleep(5000);
		
	List<WebElement> s=	driver.findElements(By.xpath("//div[@class='pcTkSc']"));
		
//		for(int i=0;i<s.size()-3;i++) {
//			
//			String elements=s.get(i).getText();
//			System.out.println(elements);
//			
//			
//			Thread.sleep(5000);
//			
//			WebElement mobile=s.get(s.size() - 3);
//			
//			System.out.println(mobile);
//				
//			
//		}
	
	 List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='pcTkSc']"));

  
     for (WebElement element : suggestions) {
         System.out.println(element.getText());
     }
   
     if (!suggestions.isEmpty()) {
         suggestions.get(suggestions.size() - 4).click();
     } else {
         System.out.println("No suggestions found!");
     }
		
				

	}

}
