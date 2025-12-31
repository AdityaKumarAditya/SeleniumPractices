package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day13DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testpages.herokuapp.com/pages/interaction/javascript-events/");
		Thread.sleep(3000);
		
		WebElement element = driver.findElement(By.id("ondoubleclick"));
		
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();						//web Element
		act.moveToElement(element).doubleClick().perform();
		

	}

}
