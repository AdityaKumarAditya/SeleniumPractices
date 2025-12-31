package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10IsSelectedProg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println("Before selecting.......");
		
		WebElement element = driver.findElement(By.xpath("//input[@value='3']"));
		System.out.println("check if it's selected before clicking= " +element.isSelected());
		element.click();
		System.out.println("checking after clicking on it to see if it's selected or not= "+element.isSelected());
		
		driver.close();
	}

}
