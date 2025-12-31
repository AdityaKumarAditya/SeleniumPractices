package partA;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day04SizePosition {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		Thread.sleep(2000);
		
		// Get the size of the window
		driver.manage().window().getSize();
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		
		// Set the Size of the browser window
		//Option -1
		driver.manage().window().setSize(new Dimension (500, 700));
		
		//Option -2
		Dimension sizee = new Dimension (800, 900);
		driver.manage().window().setSize(sizee);
		
		// Set the position of the browser window
		Point pos = driver.manage().window().getPosition();
		System.out.println(pos);
		System.out.println(pos.getX());
		System.out.println(pos.getY());
		driver.manage().window().setPosition(new Point(150, 70));
		

	}

}
