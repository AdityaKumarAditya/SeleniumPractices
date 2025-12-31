package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;



public class Day27HardAssert29Dec {
	@Test
	public void m1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		String expectedtitle = "Facebook – log in or sign up";
		
		@javax.annotation.Nullable
		String actualtitle = driver.getTitle();
		Assert.assertEquals(actualtitle, expectedtitle, "TitleMatching");
		
		driver.findElement(By.name("email")).sendKeys("Adityaaaa");
		Reporter.log("Working", true);
	}

}
