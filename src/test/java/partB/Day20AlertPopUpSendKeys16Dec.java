package partB;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day20AlertPopUpSendKeys16Dec {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoqa.com/alerts");
		
		Actions act = new Actions(driver);     //scroll down till the button visible
		act.scrollByAmount(0, 700).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.id("promtButton")).click(); //click on the button
		
		Alert popuphandle = driver.switchTo().alert();	 // take action on the popup	
		Thread.sleep(2000);
		popuphandle.sendKeys("Aditya");
		popuphandle.accept();
		
	}

}
