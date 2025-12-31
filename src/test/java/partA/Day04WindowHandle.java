package partA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day04WindowHandle {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://open.spotify.com/");
		String id = driver.getWindowHandle();
		System.out.println(id);
		
	}

}
