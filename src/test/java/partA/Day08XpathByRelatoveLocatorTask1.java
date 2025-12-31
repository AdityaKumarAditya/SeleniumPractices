package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Day08XpathByRelatoveLocatorTask1 {

	public static void main(String[] args) throws InterruptedException {
			
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement ref = driver.findElement(By.xpath("//a[@class='ico-register']"));
		driver.findElement(RelativeLocator.with(By.className("ico-login")).toRightOf(ref)).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Email")).sendKeys("Sample@mailcom");
		driver.findElement(By.id("Password")).sendKeys("password");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		Thread.sleep(1000);
		driver.close();
				

	}

}
