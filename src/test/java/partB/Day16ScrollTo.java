package partB;

import java.awt.RenderingHints.Key;
import java.awt.Window;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day16ScrollTo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://doodles.google/");
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("Window.scrollTo(0, 500");
		Thread.sleep(1000);
		js.executeScript("Window.scrollBy(0, 500");
		

	}

}
