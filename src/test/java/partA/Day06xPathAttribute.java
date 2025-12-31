package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day06xPathAttribute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.lenskart.com/");
		driver.findElement(By.xpath("//input[@enterkeyhint='search']")).sendKeys("Avatar sunglasses");
		
	}

}
