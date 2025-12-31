package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstagramUser {
		WebDriver driver;
		
		public InstagramUser(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
			
		}													
			
		@FindBy(name="username")
		private WebElement ele1;
		
		@FindBy(name="password")
		private WebElement ele2;
		
		// right click -> source -> genertate getter and setters
		
		
		public WebElement getEle1() {
			return ele1;
		}
		
		public WebElement getEle2() {
			return ele2;
		}
}
