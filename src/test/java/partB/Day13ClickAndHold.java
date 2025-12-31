package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day13ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("sachin");
		
		
		WebElement eye = driver.findElement(By.xpath("(//img[@class = 'ng-star-inserted'])[1]"));
		
		Actions act = new Actions(driver);
		act.clickAndHold(eye).perform();
		Thread.sleep(5000);
		act.release().perform();
		
	}

}
