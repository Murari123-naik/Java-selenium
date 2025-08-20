package Automation.Automation;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class tablehandile {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		String URL="https://www.hyrtutorials.com/";
		String Seleniumpractice ="//a[text()='Selenium Practice']";
		String Xpathpractice="//a[text()='XPath Practice']";
		String Already_have_an_account="//div[contains(text(),'Already have an account?')]";
		String no_of_records="//table[@id=\"contactList\"]//tbody/tr/following-sibling::tr";
		String Salary= "//tr/td[4]";
		String Employe="//table[@id=\"contactList\"]//tr/td[2]";
		
		
		
		
		driver.get(URL);
		Thread.sleep(5000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath(Seleniumpractice)).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath(Xpathpractice)).click();
		
		Thread.sleep(5000);
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		WebElement scroll=driver.findElement(By.xpath(Already_have_an_account));
		js1.executeScript("arguments[0].scrollIntoView();",scroll);
		Thread.sleep(3000);
		
		List<WebElement> records=driver.findElements(By.xpath(no_of_records));
		for(int i=0;i<records.size();i++) {
			
			List<WebElement> Salarylist=driver.findElements(By.xpath(Salary));
			List<WebElement> Employelist=driver.findElements(By.xpath(Employe));
			
			String sal = Salarylist.get(i).getText();
			String emp = Employelist.get(i).getText();
			
			String expectedsalary="5000";
			
			if(sal.equalsIgnoreCase(expectedsalary)) {
				System.out.println(emp);
			}	
		}
	}
}
