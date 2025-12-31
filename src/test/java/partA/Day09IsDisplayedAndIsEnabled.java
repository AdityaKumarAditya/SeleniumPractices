package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day09IsDisplayedAndIsEnabled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		/*
		driver.get("https://demowebshop.tricentis.com/");
		boolean text = driver.findElement(By.id("newsletter-subscribe-button")).isDisplayed();
		System.out.println(text);
		
		
		Thread.sleep(4000);
		*/
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		boolean var = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
		System.out.println(var); //return true or false
		
		driver.findElement(By.name("username")).sendKeys("aditya");
		driver.findElement(By.name("password")).sendKeys("1233435");
		
		boolean var1 = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
		System.out.println(var1);
		
		driver.close();
		
	}

}
