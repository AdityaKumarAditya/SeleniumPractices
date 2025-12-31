package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day11Keyboard_Tab_Down_TaskCopyPaste {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		Thread.sleep(3000);
		
		//driver.findElement(By.name("username")).sendKeys("SampleUserName", Keys.TAB, "SampleUserName", Keys.ENTER);
		
		WebElement select = driver.findElement(By.name("username"));
		select.sendKeys("SampleUserName");
		select.sendKeys(Keys.CONTROL, "a");
		select.sendKeys(Keys.CONTROL, "c");
		select.sendKeys(Keys.TAB, Keys.CONTROL+"v");
		
		//select.sendKeys(Keys.TAB);
		//driver.switchTo().activeElement().sendKeys(Keys.CONTROL, "v");
		
		/*
		
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Aditya", Keys.CONTROL+"a");
		name.sendKeys(Keys.CONTROL+"c");
		name.sendKeys(Keys.TAB, Keys.CONTROL+"v");
		*/
		
		
		
	}

}
