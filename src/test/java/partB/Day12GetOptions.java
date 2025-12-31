package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12GetOptions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(3000);

		
		WebElement month = driver.findElement(By.id("month"));  // here it just the id of the month...
		Select sel = new Select(month);							// creating a new variable sel which has month field location/id
		List<WebElement> options = sel.getOptions();			//now we are getting all the option available in month ans storing it 
																	//in options which is webelement type - now option have all the month names
		
		for (WebElement ele : options)					// converting list to webelement usign for loop
			
		{
			System.out.println(ele.getText());			// getText will get all the months name
		}
		
		
	}

}
