package Automation.Automation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class launch_browser {
	
	public void LaunchApp(String browser, String url){
			
		WebDriver driver = null;
		
		switch (browser.toLowerCase()) {
		case "chrome":
			System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
			driver = new ChromeDriver();
			break;
		case "edge":
			System.setProperty("webdriver.edge.driver", "./drivers/msedgedriver.exe");
			driver = new EdgeDriver();
			break;
 
		case "firefox":
			System.setProperty("webdriver.gecko.driver", "./drivers/geckodriver.exe");
			driver = new FirefoxDriver();
 
			break;
 
		default:
			System.out.println("Inavlid Browser" + browser);
			return;
 
		}
	
		driver.get(url);
		driver.manage().window().maximize();
 
	}
 
	public static void main(String[] args) {
		
		launch_browser sc = new launch_browser();
		sc.LaunchApp("Chrome", "https://app.simplifyqa.ai/login");
		sc.LaunchApp("edge", "https://app.simplifyqa.ai/login");
		sc.LaunchApp("firefox", "https://app.simplifyqa.ai/login");
 
	}

}
