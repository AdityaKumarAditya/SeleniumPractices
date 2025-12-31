package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day07xPathBySurroundings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/gift-cards"); 
		driver.findElement(By.xpath("//a[text()='$5 Virtual Gift Card']/../..//input[@value='Add to cart']")).click(); 

	}

}
