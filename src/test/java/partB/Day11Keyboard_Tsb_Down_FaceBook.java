package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day11Keyboard_Tsb_Down_FaceBook  {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(3000);
		
		WebElement select = driver.findElement(By.id("day"));
		select.click();
		select.sendKeys(Keys.ARROW_DOWN);
		select.sendKeys(Keys.ARROW_DOWN);
		select.sendKeys(Keys.ARROW_DOWN);
		select.click();
	}

}
