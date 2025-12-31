package partB;

import java.nio.channels.SelectableChannel;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12DelectOptoions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(5000);
		
		//Identifying the table using ID as Car
		WebElement cars = driver.findElement(By.id("cars"));
		
		//Creating an object of Select class and passing cars as an reference
		Select sel = new Select(cars);
		
		//Using sel selecting the items in the table.
		sel.selectByVisibleText("Volvo");
		Thread.sleep(1000);
		
		sel.selectByVisibleText("Saab");
		Thread.sleep(1000);
		
		sel.selectByVisibleText("Audi");
		
		sel.selectByVisibleText("Opel");
		
		//Deselecting the items from the table
		Thread.sleep(1000);
		// sel.deselectAll();  - de-select all the options
		sel.deselectByVisibleText("Volvo");
		Thread.sleep(1000);
		
		//Print the first selected option using getText. it always choose using Index
		WebElement firstselectedoption = sel.getFirstSelectedOption();
		System.out.println("Print First Selected Option: "+firstselectedoption.getText());
		
		// gettting all the selected option using getAll method and printing all of them using for loop.
		List<WebElement> allselectedoption = sel.getAllSelectedOptions();
		
		for(WebElement print : allselectedoption)
		{
			System.out.println("Print All selected Option: "+print.getText());
		}
			
		driver.close();
	}

}
