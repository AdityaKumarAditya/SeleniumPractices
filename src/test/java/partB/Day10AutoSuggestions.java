package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10AutoSuggestions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("iphone");
		
		
		//Get the list of the item displayed after entering iphone and print them.
		Thread.sleep(2000);
		List<WebElement> iphonelist = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']"));
		for(WebElement element : iphonelist)
		{
			System.out.println(element.getText());
		}
		
		
		
		
		
		//Selecing particular iphone from the list
		driver.findElement(By.xpath("//li[@class='_3D0G9a'][2]")).click();
		String element = driver.findElement(By.xpath("//div[@class='RG5Slk' and contains(text(), 'Apple iPhone 15 (Blue, 128 GB)')]")).getText();
		System.out.println(driver);
	}

}
