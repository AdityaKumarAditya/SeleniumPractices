package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day05Task1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("ico-register")).click();
		
		driver.findElement(By.id("gender-male")).isSelected();
		driver.findElement(By.name("FirstName")).sendKeys("Aditya");
		driver.findElement(By.name("LastName")).sendKeys("S");
		driver.findElement(By.id("Email")).sendKeys("adiiii.aditya@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("123123");
		driver.findElement(By.id("register-button")).click();
			
		Thread.sleep(3000);
		driver.close();
	}

}
