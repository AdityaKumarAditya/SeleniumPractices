package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day11Keyboard_Tab_Down {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		Thread.sleep(3000);
		driver.findElement(By.name("username")).sendKeys("adi@gmail.com", Keys.TAB,"Pas123", Keys.ENTER);
		
		driver.close();
	}

}
