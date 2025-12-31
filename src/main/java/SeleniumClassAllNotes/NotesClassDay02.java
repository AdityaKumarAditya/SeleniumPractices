package SeleniumClassAllNotes;

public class NotesClassDay02 {
	/*
	 			
	 														Selenium Components
	 														 		|
	 							<---------------------------------------------------------------->			
	 						    |						|					|					 |
	 						 Selenium RC		   Selenium IDE			Selenium Grid	 Selenium WebDriver
	 						   2004   			      2006				   2008					2009
	 			
	 			
	 			Selenium RC: - RC starts for remote control
	 						 - first tool came under selenium
	 						 - script based tool to automate web application
	 						 - supports all major browser, OS, programming language
	 						 
	 						 
	 						   Selenium Command ---> RC server ---> Browser
	 						 
	 						 - RC server doesn't inject JS into browser and translate
	 						 - Selenium command to JS and send it to browser 
	 		   
	 		   				   Disadvantage: - Separate RC server is mandatory, servers are expensive and consumes huge memory
	 		   				                 - lag in performance
	 		   				                 - it can't support web based application
	 		   
	 		   
	 		   
	 		   
	 		   Selenium IDE: - Integrate Development Enviorment
	 		   				 - record and playback tool
	 		   				 - Scripting is easy
	 		   				 - it generates a script which can be used later
	 		   				 
	 		   				   Disadvantage: - complex scenarios can't be automated
	 		   				 				 - support only chrome and firefox
	 		   				 				 - Data driver testing is not possible
	 		   
	 		  
	 		  Selenium Grid: - Not important
	 		  
	 		  
	     Selenium WebDriver: - easy to understand
	     					 - simple and robust
	     					 - Drivers browsers effectively
	     					 - Multiple programming language can be used to develop script
	     					 
	     					 
	     					 
	     					   Difference between Selenium 3 and Selenium 4
	     					   
	     					   
	     					   						Selenium 3				|				Selenium 4
	 		   				   1. First line of code:						| 1. First line of code: 
	 		   				  	    System.getProperty("key","value");  	|      WebDriver driver = new FirefoxDriver();
	 		   				  												|
	 		   				   2. Second line of code:						| 2. Second line of code:
	 						        WebDriver driver = new FirefoxDriver();	|      driver.manage().window().maximize();
	 						   												|
	 						   3. JSON wire protocol						| 3. W3C protocol 
	 						   												|
	 						   4. Time can be given in seconds				| 4. Time can be given in hour, minute, and seconds 
	 						   
	 						   
	 						   
	 						   
	 Selenium Architecture: - Based on client server Architecture	
	 				   		- Depends on request and response
	 				   			
	 						  
	 						    
	 						     
	 						    	Client														  Server
	 						   		   
	 						   		   
	 						   		   						|								
	 						    -----------------			| 								----------------------	
	 							|        Run    |			|								|					 |  HTTP Request
								|			    |-----------|------ HTTP Request----------->| Edge Driver		 |-----------------> Edge
								|			    |			|								| 					 |
								|Java		    |			|								|					 |	
								|Python			|			|	------------------			| Chrome Driver		 |-----------------> Chrome
								|C#				|			|   |				  |			|					 |
								|Ruby			|			|	|				  |			| 					 |
								|				|			|	|  W3C protocol	  |			| Gecko Driver		 |-----------------> Firefox
								|				|			|	|				  |			|					 |
								|				|			|	|				  |			|					 |
								|				|			|	-------------------			| Safari Driver		 |-----------------> Safari
								|				|			|								|					 |
								|				|			|								|					 |	
								|				|<----------|-------HTTP Response-----------|					 |<---HTTP Response--							
								-----------------			|								----------------------	
								JSON -  upto 3.0, W3C 4.0	|									Browser driver
															|									.exe file
															|
								World wide web consortium
								1. Faster than Json
								2. Effective in nature
								3. Secure
								4. Inter web operaatorbality (How browser should communicate with the application)


																
												Selenium WebDriver Architecture
												   Coding level architecture
												   
												   Whenever there is a connection between 2 interface we call it as Extends
												   Whenever there is a connection between a class and an interface we call it Implements
										
										
															SearchContext<i>
																  |
																  |
															 	  |
															 WebDriver <i>
															  	  |
								TakesScreenshot<i>				  |					JAVAScriptExecute<i>
												  \				  |					/
												   \			  |				   /
													<-----RemoteWebDriver <c>---->				
																  |
																  |
																  |
								FireFoxDriver <c> --------------->|<----------------SafariDriver <c>			
																  |
																  |
														  ChromiumDriver <c>
																  |
																  |
											ChromeDriver <c>----->|<------EdgeDriver <c>
											

											
			Search Context: -Provide a mechanism to search a web element on a web page
			 				-Abstract method
			 					findElement()
			 					findElements()
			 					
			     WebDriver: - it provide a mechanism to perform browser related actions
			     			- 11 abstract method + 2 inherited method from search context
			     			  1. get()
			     			  2. getTitle()
			     			  3. getCurrentUrl()
			     			  4. getPageSource()
			     			  5. close()
			     			  6. quit()
			     			  7. manage()
			     			  8. navigate()
			     			  9. getWindowHandle()
			     			  10. getWindowHandles()
			     			  11. SwitchTo()
			     			  
			     			  
			    3. TakesScreenShot()- allow to take a screenshot of particular webpage
			        abstract method - getScreenShotAs()
			       	
			    4. JavaScriptExecute()- write the code in browser understandable language 
			       2 abstract method  - executeScript()
			       					  - executeAsyncScript()
			
			 
			 
			 
			 
			 
			 
			 
			 
			 
			 
							





*/
}
