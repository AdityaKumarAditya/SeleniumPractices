package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day08XpathByAxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Search']/preceding-sibling::input")).sendKeys("Books");
									// -//input[@value='Search']/following-sibling::input"
		
		
		//wirting Mobile in the search box with the help of relative locator
		Thread.sleep(2000);
	
		driver.close();
	}

}
