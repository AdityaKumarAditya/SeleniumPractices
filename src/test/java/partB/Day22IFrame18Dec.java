package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day22IFrame18Dec {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		/*switch to frame where we need to enter the value /switch is possible by passing id of the frame or using xpath*/
		
		//driver.switchTo().frame(driver.findElement(By.id("singleframe")));
		//driver.switchTo().frame(0);
		driver.switchTo().frame("singleframe");
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Aditya");
		
		/*One the action is performed we need to switch the control back to either parent frame or bydefault one*/
		
		//driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("SwitchTo")).click();
		
		
	}

}
