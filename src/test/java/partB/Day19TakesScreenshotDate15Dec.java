package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Day19TakesScreenshotDate15Dec {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  // when my element is visible then it can continue further without waiting all for 10 seconds
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("Aditya");
		driver.findElement(By.id("pass")).sendKeys("A@ad123");
		
		Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		File prem = new File("EvidanceScreenshots/facebook.png");
		FileHandler.copy(temp, prem);
		
		
		driver.close();
		
		};
		

	}


