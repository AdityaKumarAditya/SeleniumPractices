package SeleniumClassAllNotes;

public class NotesClassDay19Date15Dec {

	
	/*
	 		TakesScreenshot
	 		2 Implementation
	 		1. RemoteWebDriver <<c>>  ScreenShot of Webpage
	 		2. RemoteWebElement <<c>> Scrneenshot of webelement
	 		
	 		Abstract Method getScreenshotAs()
	 		OutputTyoe as an Argument
	 		File
	 		Byte
	 		Base64
	 		
	 		How to take a screenshot of a webPAge
	 		
	 		1. typeCasting
	 	 		TakesScreenshot ts = (TakesScreenshot)driver;
	 	 	
	 	 	2. Take Screenshot
	 	 		File temp = ts.getScreenshotAs(OutputType.File);
	 	 	
	 	 	3. Create a permanent location
	 	 		File location = new File("Path to the directory/filenae.png OR .jpeg")
	 	 	
	 	 	4. Cope the screenshot from temp to location
	 	 		FileHandler.copy(temp, perm);
	 	 	
	 	 	 -----------------Prog: Day19TakesScreenshotDate15Dec----------------------------
	 	 	 
	 	 	 -----------------Prog: Day19Task1Youtube15DecClass-------------------------------
	 	 
	 	 	Take Screenshots of a WebElement
	 	 	
	 	 	1. Locate the webElement
	 	 	   WebElement ref = driver.findElement(by.locator).getScreenshotAs(OutputType.File);
	 	 	   
	 		2. Create a permanenet location
	 		   file perm = new file("FolderName")
	 		   
	 		3. Copy the SS
	 		   FileHandler.copy(temp, perm);
	 		   
	 		--------------------   Prog: Day19TakeScreenshotWebElementDec15--------------------------
	 		
	 		------------------------Prog: Day19TaskWebElementScreenshot15Dec---------------------
	 * 
	 */
}
