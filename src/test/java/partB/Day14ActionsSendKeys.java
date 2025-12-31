package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day14ActionsSendKeys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		WebElement username = driver.findElement(By.name("username"));
		
		Actions act = new Actions(driver);
		//act.click(username).sendKeys("Rohit").perform();
		act.sendKeys(username, "Rohit").perform();
		

	}

}
