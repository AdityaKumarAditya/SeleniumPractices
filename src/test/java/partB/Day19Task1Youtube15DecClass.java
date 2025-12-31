package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day19Task1Youtube15DecClass {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.youtube.com/");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name = 'search_query']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//button[@title= 'Search']")).click();
		
		Thread.sleep(3000);
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File taken = screenshot.getScreenshotAs(OutputType.FILE);
		File stored = new File("./EvidanceScreenshots/youtube.png");
		org.openqa.selenium.io.FileHandler.copy(taken, stored);
		
		Thread.sleep(1000);
		driver.close();
	}

}
