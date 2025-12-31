package partA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day06TagName {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://flipkart.com/");
		Thread.sleep(3000);
		
		List<WebElement> link = driver.findElements(By.tagName("div")); // counts total number of tag using div and save it in link
		System.out.println(link.size()); // printing the size f the tag here.
		driver.close();

	}

}
