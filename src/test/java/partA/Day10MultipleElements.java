package partA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10MultipleElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> element = driver.findElements(By.tagName("a"));  // finding elements with tag name a on flipkart land page
		
		System.out.println("Size:- "+element.size()); // retrun the size.
		
		//System.out.println(element.get); - getText will not be an option as it is element type and currentle "element" is elements type
		//converting element to links which is webelement type and priting all the links
		
		for(WebElement links : element)			// using loop to print all the elements as get te
		{
			System.out.println(links.getText());
		}
		
		driver.close();
	}

}
