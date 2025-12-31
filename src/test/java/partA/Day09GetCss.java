package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day09GetCss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		WebElement cssvalue = driver.findElement(By.linkText("Try actiTIME for Free"));
		
		System.out.println(cssvalue.getCssValue("border-radius"));
		System.out.println(cssvalue.getCssValue("height"));
		System.out.println(cssvalue.getCssValue("margin"));
		System.out.println(cssvalue.getCssValue("cursor"));
		System.out.println(cssvalue.getCssValue("color"));

	}

}
