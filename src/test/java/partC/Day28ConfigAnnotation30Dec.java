package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

// Execution priority = BeforeSuite(DB Open) -> BeforeTest(Pre-condition)-> BeforeClass(launch browser) -> @Test(TC1 Execution) -> BeforeMethod(Sachin & Sachin123)
// 					    -> AfterMethod(Logout) -> @Test(TC2 execution) -> AfterMethod(Logout) -> @AfterClass(Browser closed) -> @AfterTest(pre-condition closed)
//						-> @AfterSuite(DB closed)

public class Day28ConfigAnnotation30Dec {
		WebDriver driver;
		
		@Test
		public void f1(){
			Reporter.log("TC1 Execution", true);
		}
		
		@Test
		public void f2(){
			Reporter.log("TC2 execution", true);
		}
		
		@BeforeClass
		public void beforeclass() throws InterruptedException{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		Reporter.log("Launch Browser", true);
		Thread.sleep(2000);
		}
		
		@BeforeMethod
		public void beforemethod() {
			driver.findElement(By.id("email")).sendKeys("Sachin");
			driver.findElement(By.id("pass")).sendKeys("Sachin123");
		}
		
		@AfterMethod
		public void aftermethod() {
			Reporter.log("Logout", true);
		}
		
		@AfterClass
		public void afterclass() {
			driver.quit();
			Reporter.log("broswer closed", true);
		}
		
		@BeforeTest
		public void beforetest()
		{
			Reporter.log("Pre-condition", true);
		}
		
		@AfterTest
		public void aftertest()
		{
			Reporter.log("pre-condition closed", true);
			
		}
		
		@BeforeSuite
		public void beforesuit()
		{
			Reporter.log("DB Open", true);
		}
		
		@AfterSuite
		public void aftersuit()
		{
			Reporter.log("DB closed", true);
		}
}
 