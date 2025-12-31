package partB;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day15JavaScriptExecutorScrollBy {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://doodles.google/");
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1500)");
		Thread.sleep(2000);
		js.executeScript("scrollBy(0, 1500)");
		Thread.sleep(1000);
		js.executeScript("scrollBy(0, 1500)");
	}

}