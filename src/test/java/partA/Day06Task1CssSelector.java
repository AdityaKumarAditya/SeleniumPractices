package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day06Task1CssSelector {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//find element using cssSelector - tagname[AttributeName='attributevalue'];
		driver.findElement(By.cssSelector("input[value='Search store']")).sendKeys("Demo");
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		
		driver.close();

	}

}
