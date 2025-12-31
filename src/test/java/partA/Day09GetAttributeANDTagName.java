package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day09GetAttributeANDTagName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		WebElement attribute = driver.findElement(By.linkText("Try actiTIME for Free"));
		
		System.out.println(attribute.getAttribute("href"));   // getAttribute helps to find the values of 
		System.out.println(attribute.getAttribute("class"));   //
		
		
		//Get tagname
		WebElement tag = driver.findElement(By.linkText("Try actiTIME for Free"));
		System.out.println("TagName is: "+tag.getTagName());				//retrun tag name of Try actiTIME for Free
		
		driver.close();
		
	}

}
