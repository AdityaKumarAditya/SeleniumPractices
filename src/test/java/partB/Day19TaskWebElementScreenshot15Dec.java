package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day19TaskWebElementScreenshot15Dec {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://open.spotify.com/");
	
		File taken = driver.findElement(By.xpath("//input[@role = 'combobox']")).getScreenshotAs(OutputType.FILE);
		File copied = new File("./EvidanceScreenshots/Soptify.png");
		org.openqa.selenium.io.FileHandler.copy(taken, copied);
		driver.close();
		
		

	}

}
