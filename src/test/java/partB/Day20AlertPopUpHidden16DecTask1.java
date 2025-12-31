package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day20AlertPopUpHidden16DecTask1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.easemytrip.com/ ");
		driver.findElement(By.id("ddate")).click();
		//Thread.sleep(1000);
		//driver.findElement(By.id("img2Nex")).click();
		//driver.findElement(By.id("img2Nex")).click();
		//driver.findElement(By.id("trd_3_18/03/2026")).click();
		
		for(;;) // infinite for loop
		{
			try
			{
				driver.findElement(By.id("trd_3_18/03/2026")).click();  // will try to find the 18th match and select
				break;
			}
			catch(Exception e)
			{
				driver.findElement(By.id("img2Nex")).click();   // if not find in try then click on on the next button until 18 march visible
				
			}
		}
		

	}	

}
