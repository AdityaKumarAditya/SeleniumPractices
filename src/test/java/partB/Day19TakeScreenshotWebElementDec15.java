package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day19TakeScreenshotWebElementDec15 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.facebook.com/");
		File temp = driver.findElement(By.xpath("//button[text() = 'Log in']")).getScreenshotAs(OutputType.FILE);
		
		File perm = new File("./EvidanceScreenshots/facebook1.png");
		org.openqa.selenium.io.FileHandler.copy(temp, perm);
		
	}

}
