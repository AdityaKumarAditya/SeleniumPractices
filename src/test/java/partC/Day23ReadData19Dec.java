package partC;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day23ReadData19Dec {

	//reading user name and password from notes
	
	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./ConfigData/BasicSel.Properties");
		Properties prop = new Properties();
		prop.load(fis);
		String username = prop.getProperty("UN");
		String passwd = prop.getProperty("Pwd");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(passwd);

	}

}
