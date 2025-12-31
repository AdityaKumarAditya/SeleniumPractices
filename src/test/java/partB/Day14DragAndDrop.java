package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day14DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		
		// http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html
		
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement taget =  driver.findElement(By.id("droppable"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source, taget).perform();
		
	}

}
