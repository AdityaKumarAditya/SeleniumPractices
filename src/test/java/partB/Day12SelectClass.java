package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12SelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name = 'firstname']")).sendKeys("Aditya");
		driver.findElement(By.xpath("//input[@name = 'lastname']")).sendKeys("123456");
		
		WebElement day = driver.findElement(By.id("day"));
		WebElement month = driver.findElement(By.id("month"));
		WebElement year = driver.findElement(By.id("year"));
		
		Select sel1 = new Select(day);
		sel1.selectByIndex(4);
		
		Select sel2 = new Select(month);
		sel2.selectByValue("8");
		
		Select sel3 = new Select(year);
		sel3.selectByVisibleText("1990");
		
		//isMultiple - check if multiple options are selected and based on the return true or false
		System.out.println(sel3.isMultiple());  			//return true and false
		
		
		
		
		
		
		
		
		
		
		

	}

}
