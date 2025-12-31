package partA;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day04SwitchToAndWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/5407");
		Thread.sleep(20000);
		driver.findElement(By.id("compare")).click();
		
		//get the key or the unique id key of the current window and store it in parent variable which is String type
		String parent = driver.getWindowHandle();
		
		//same as above but there are multiple windows so using set
		//As there are multiple windows handling we are using set of string - collection class string.
		Set<String> child = driver.getWindowHandles(); // child received 4 window ids.
		System.out.println(child);
		
		//removing control from parent window - making sure it doesnt get confuse so we  remove parent window.
		child.remove(parent);
		
		//why for loop - to navigate to all 3 windows we are using for loop
		for(String id : child)
		{
			Thread.sleep(3000);
			driver.switchTo().window(id);
			Thread.sleep(2000);
			driver.close();
		}
		
		//After navigating to all window switch back to parent.
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		driver.close();

}
}
