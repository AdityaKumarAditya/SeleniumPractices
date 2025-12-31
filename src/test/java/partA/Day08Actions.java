package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day08Actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		WebElement text = driver.findElement(By.id("small-searchterms"));
		
		text.sendKeys("Mobileee");
		Thread.sleep(2000);
		
		text.clear();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@type = 'submit']")).submit();
		Thread.sleep(2000);
		
		driver.close();
		
	
	
	}

}
