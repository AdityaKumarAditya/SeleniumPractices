package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Day27SoftAssert29Dec {
	
	@Test
	public void m1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		String expectedTitle =  "Facebook – log in or sign ud";
		
		@javax.annotation.Nullable
		String actualtitle = driver.getTitle();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualtitle, expectedTitle, "title");
		
		driver.findElement(By.name("email")).sendKeys("Adityaaaa");
		Reporter.log("Step1", true);
		soft.assertAll();
	}

}
