package partB;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day21WindowPopup17Dec {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(4000);
		
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles(); // as there could be several windows on the new tab
		child.remove(parent); // removed access from parent
		
		for(String ele : child)   // using forlop as there could be multiple windows
		{
			driver.switchTo().window(ele); // switching to child window
			Actions act = new Actions(driver);  
			WebElement username = driver.findElement(By.xpath("//span[text()= 'Email address or phone number']"));
			WebElement password = driver.findElement(By.xpath("//span[text()= 'Password']"));
			act.click(username).sendKeys("Aditya").perform();
			act.click(password).sendKeys("1234").perform();
		}
	

	}

}
