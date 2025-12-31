package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day06TaskLenskartExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.lenskart.com/");
		Thread.sleep(2000);
		
		//using  xpath by attribute:
		driver.findElement(By.xpath("//input[@enterKeyhint='search']")).sendKeys("Sunglasses");
		driver.findElement(By.xpath("//input[@enterKeyhint='search']")).click();
		Thread.sleep(3000);
	
		
		//using Text xpath - //tagname[text()='textvalue'];	
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		driver.close();
	}

}
