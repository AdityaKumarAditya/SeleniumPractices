package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

	public class Day08XpathByRelativeLocators {

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
						
			//wirting Mobile in the search box with the help of relative locator toLeftOf
			WebElement ref = driver.findElement(By.xpath("//input[@type='submit']"));	//find the Search button here and saving it in ref
			driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(ref)).sendKeys("Mobile");  // finding the text field left to the search button and writing Mobile
			
			driver.close();
	}

}
