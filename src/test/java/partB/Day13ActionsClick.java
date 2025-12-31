package partB;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day13ActionsClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/"); 
		Thread.sleep(2000);
		WebElement src = driver.findElement(By.xpath("//span[text()= 'Log in with Facebook']"));
			
		Actions act = new Actions(driver);
		act.click(src).build().perform();  // click web Element -- older version
		
		// act.moveToElement(src).click().perform();-- same as above but works the same way
		
		
		
		
	}

}
