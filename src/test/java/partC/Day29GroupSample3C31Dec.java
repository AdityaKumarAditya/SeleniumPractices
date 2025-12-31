package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Day29GroupSample3C31Dec {
	@Test(groups = "regression")
	
	public void sample3() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://mvnrepository.com/artifact/org.testng/testng/7.11.0");
		Thread.sleep(2000);
		driver.close();
	}

}


