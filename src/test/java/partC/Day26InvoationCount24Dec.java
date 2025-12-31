package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Day26InvoationCount24Dec {
	
	@Test(invocationCount = 3)  //invocation count repeat the same test case as per the set number
	
	public void login() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.instagram.com/"); 
	Thread.sleep(2000);
	driver.close();
	
			
	}

}
