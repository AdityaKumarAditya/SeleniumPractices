package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day08GetText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.findElement(By.id("register-button")).click();
		WebElement ref = driver.findElement(By.xpath("//span[contains(text(), 'First')]"));
		System.out.println(ref.getText());
		
		driver.close();

	}

}
