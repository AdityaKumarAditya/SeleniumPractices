package partA;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day09GetLocationAndGetSize {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		Point loc = driver.findElement(By.xpath("//button[@type='submit']")).getLocation();
		System.out.println(loc);
		System.out.println(loc.getX());
		System.out.println(loc.getY());
		
		
		Thread.sleep(2000);
		Dimension size = driver.findElement(By.xpath("//button[@type='submit']")).getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		System.out.println(size);
		
		driver.close();

	}

}
