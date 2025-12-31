package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day07XpathIndexing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/search?q=mobile");
		driver.findElement(By.xpath("(//input[@type= 'text'])[3]")).sendKeys("12233");
		driver.close();
	}

}
