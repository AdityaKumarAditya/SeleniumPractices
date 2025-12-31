package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day20AlertPopUpHidden16Dec {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.easemytrip.com/ ");
		driver.findElement(By.id("ddate")).click();
		driver.findElement(By.id("fiv_3_31/12/2025")).click();
		
		Thread.sleep(2000);
		driver.close();

	}

}
