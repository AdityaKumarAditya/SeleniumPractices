package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day25Task1StakeException23Dec {
	
	// once page is refresh the address of the webpage changes sometimes. 

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.name("username")).sendKeys("Aditya");
		driver.findElement(By.name("password")).sendKeys("Passsword123");
		
		driver.navigate().refresh();
		
		driver.findElement(By.name("username")).sendKeys("Aditya");
		driver.findElement(By.name("password")).sendKeys("Passsword123");

	}

}
