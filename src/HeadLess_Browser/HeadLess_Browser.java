package HeadLess_Browser;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Utilities.Reusability;

public class HeadLess_Browser {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "./chrome Browsers jars/chromedriver");
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("headless");
		options.addArguments("window-size=1366x768");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturesScreenshot(driver,"1. launch application");
		
		System.out.println("browser Title is :"+ driver.getTitle());
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("log_email")).sendKeys("56483458");
		Reusability.capturesScreenshot(driver,"2.Enter Username");
		
		
		driver.findElement(By.id("log_password")).sendKeys("pawanroy");
		Reusability.capturesScreenshot(driver,"3. Enter password");
	    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	    
	    Reusability.capturesScreenshot(driver,"4. Click Sumbit application");
	    
		
		
		
		
		
	}

}
