package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day16DisabledElementClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.oracle.com/java/technologies/javase-jdk24-doc-downloads.html");
		
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("jdk-24.0.2_doc-all.zip")).click();  // clicking on the download button
		Thread.sleep(2000);
		
		WebElement disabled = driver.findElement(By.linkText("Download jdk-24.0.2_doc-all.zip")); // getting the button and storing it in diabled
				
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", disabled); // clicking on disabled which will initiate the download
		
		Thread.sleep(2000);
		driver.close();
	}

}
