package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjectModel.InstagramUser;

public class Day25POMIntagramUser {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		
		InstagramUser insta = new InstagramUser(driver);
		insta.getEle1().sendKeys("Adiiiii");
		
		insta.getEle2().sendKeys("Passowrd");

	}

}

//part of the code is in src/main/java folder as it was POM way writing code