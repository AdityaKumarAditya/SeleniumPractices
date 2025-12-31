package SeleniumClassAllNotes;

public class NotesClassDay04 {
	
	/*
	 		WebDriver Methods: - manage() - retur type is options(Interface in selenium)
	 						   - it is used to manage
	 						     1. window()
	 						     2. timeout()
	 						     3. cookies()
	 					
	 		window() return type is windows(interface in selenium)
	 		
	 		
	 		
	 		1. Maximize()
	 						it is used ot maximize the browser window
	 						driver.manage().window().maximize()
	 		
	 		2.minimize()	
	 		 				it is used to minimize the browser window
							driver.manage().window().minimize()
	 		
	 		3.fullscreen()	
	 		 				it is used to minimize the browser window
							driver.manage().window().fullscreen()
						
			-------------------------------Program: Day4MaximumFull.java------------------------------
		
	 		4.getSize()	
	 		 				it is used to get the height and width of the browser window
	 		 				Return type is Dimension{Class in Selenium}
							
							driver.manage().window().getSize()
										
			5.setSize()	
	 		 				it is used to set the height and width of the browser window
														
							driver.manage().window().setSize(new Dimension (int width, int height))
							OR
							Dimension size = new Dimension(800, 900);
			6.getPosition()	
	 		 				it is used to get the the position of the browser window
							Return type is Point{Class in selenium}
 							
 							Point pos = driver.manage().window().getPosition();
 					
 			7.setPosition()	
	 		 				it is used to set the the position of the browser window
							Return type is Point{Class in selenium}
 							
 							Point pos = driver.manage().window().setPosition(new Point (x,y));
 			
 			
 			-------------------------------Program: Day4Size.Position.java------------------------------
 			   
 			
 			   8.Navigate()	
	 		 				it is used to navigate within the application.
	 		 				Return type is Navigation{Interface in Selenium}
	 		 				1. to(String url)
	 		 				2. forward()
	 		 				3. back()
	 		 				4. refresh()
	 	
	 	
 							get() - it is used to open a particular application
 								  - return type is void
 							
 							
 							
 					   Navigate() - it is used to perform function like opening the app
 										 forward, back, refresh
 									   - Return type is Navigation
 									   
 									   
 				   to(String url) - it is another way of the application wihtout using get()
 				   					driver.navigate.to("String url")
 				   
 				   		forward() - it is used to navigate in the forward direction
 				   			 		driver.navigate.forward()
 				   			 
 				   		   back() - it is used to navigate back direction
 				   		
 				   		refresh() - it is used to refresh the webpage
 				   					return type is void
 				   					
 				   					driver.navigate().refresh();
 				 
 				 -------------------------------Program: Day4Navigate.java------------------------------
 				  
 				9. getWindowHandle() - it is used to capture the window id of the webpage where driver control is present
 									   (Parent page)
 									   return type is String
 									   
 				
 				
 				
 				10. getWindowHandles() - it is used to capture all the window ids of the webpage that are opened
 									   - return type is Set<String>
 									   - it is used to get multiple window ids of webpage{parent and child}
 									   
 				
 				11. SwitchTo()  -it is used to switch Driver control
 								-1. windows()
 								-2. frame()
 								-3. alert()
 								
 								- return type is TargetLocator (interface in selenium)
 								
 								in selenium driver control would be present in parent window
 								in order to change the control to child to perform any task we need to switch the control
 				
 				-------------------------------Program: Day4SwitchToAndWindowHandle.java------------------------------
 									   
 									  
 									   
 							
							
							
							
							
							
							
							
	 
	 */

}
