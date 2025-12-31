package SeleniumClassAllNotes;

public class NotesClassDay03 {
	
	/*				To Launch an Empty Browser
	  				
	 				ChromeDriver driver = new ChromeDriver();
	 				EdgeDriver driver = new EdgeDriver();
	 				
	 				Upcasting
	 					
	 				WebDriver driver = new ChromeDriver(); -- 1st line of code
	 				
	 				
	 				WebDriver -- Interface
	 				Driver    -- Reference variable
	 				new       -- keyword
	 		  ChromeDriver()  -- Constructor calling statement
	 		  
	 		  
	 		  		Advantage: 1. code optimization
	 		  				   2. Achieve Runtime polymorphism
	 		  				   3. Achieve Cross browser Testing
	 		  				   
	 		  		
	 		  		WebDriver Methods
	 		  		
	 		  		------------------------Program: Day3GetMethods.java -------------------------------
	 		  		
	 		  		1. get(String url) - used to navigate to web application
	 		  						   - Return type is void
	 		  						   - url should be a fully qualified path
	 		  						   - we will get "InvalidArgumentException"
	 		  						   			driver.get("www.facebook.com");
	 		  		
	 		  		2. getTitle()	   - it is used to capture the title of the webpage
	 		  						   - it is used for the validation purpose
	 		  						   - Return type is String
	 		  									String title = driver.getTitle();
	 		  									System.out.Println(title);
	 		  					
	 		  		
	 		  		3. getCurrentUrl() - used to capture the url of the webpage
	 		  		 				   - validation purpose
	 		  		 				   - Return type is String
	 		  		 				   			String url = driver.getCurrentTitle();
	 		  									System.out.Println(url);
	 		  		 				   
	 		  		4. getPageSource() - used to capture the source code of webpage
	 		  						   - used to the validation purpose
	 		  						   - Return type is String
	 		  						   			String source = driver.getPageSource();
	 		  									System.out.Println(source);
	 		  		
	 		  		-----------------------Program: Day3CloseQuit.java------------------------------
	 		  		
	 		  		5. close()		   - to close the webpage where the driver control is present
	 		  						   - return type is void
	 		  						   			driver.close(); 

	 		  		6. quit()		   - to close the web page which is opened by selenium (parent and child)
	 		  						   - return type is void
	 											driver.quit(); 
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 				
	 */

}
