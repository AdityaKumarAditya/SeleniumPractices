package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day14ScrollByAmount {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		//act.scrollByAmount(0, 1000).perform();
		
	    WebElement account = driver.findElement(By.linkText("My account"));
	    act.scrollToElement(account).perform();
	    
	    driver.close();
	   
	}

}

