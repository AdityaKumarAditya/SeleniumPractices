package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day22FileUploadPopup18Dec {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.naukri.com/");
		driver.findElement(By.partialLinkText("Register")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[@class='focusable optionWrap  '])[1]")).click();
		driver.findElement(By.id("resumeUpload")).sendKeys("D:\\_profile\\documents\\AdityaKumarCoverLetter.pdf");
		
	
				

	}

}
