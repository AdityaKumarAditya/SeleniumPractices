package SeleniumClassAllNotes;

public class NotesClassDay08 {
	
	/*															preceding 				following	
	 	Xpath by Axes:- 	1. following sibling   --   Aditya <------------ Mahavir ------------->Kirparam
	 						2. Preceding sibling  
	 						3. Ancestor
	 						4. parent
	 						5. descendant 
	 						6. child
	 							
	 							//tagname[@AN='AV']/axes-name :: tagname
	 							//tagname[text()='TV']/axes-name :: tagname
	 		
	 		----------------Program: Day8XpathByAxes----------------------------
	 		
	 	
	Relative locators:- 	1. above()
	  					 	2. below()
	  					 	3. toRightOf()
	  					 	4. toLeftOf()
	  					 	5. near()
	  					 
	  					 	   WebElement ref = driver.findElement(by.locator)
	  					 	   driver.findELement(RelativeLocator.with(by.locator).above(ref));
	  					 
	  					 	   WebElement ref = driver.findElement(by.locator)
	  					 	   driver.finfElement(RelativeLocator.with(by.locator).below(ref));
	  			
	  		----------------Program: Day8XpathByRelativeLocators------------------------------
	  				 	   
	  				 	   goto demoshop and click on computers using books
	  					 	   
	  		----------------Program: Day8XpathByRelatoveLocatorTask1------------------------------			 	   
	  

WebElement Architecture:- 				Searchcontext<i>				TakesScreenshot<i>
														\				/
														 \			   /
														  \			  /
														  WebElement<i>
														  	     |
														  	     |
														  	     |
														RemoteWebElement<c>	
								
							WebElement<i> - it provide a machanism to perform action on webelements
							
							
							Actiona							getters								verification
							1. click()						1. getText()						1. isDisplayed()
							2. submit()						2. getAttribute()					2. isEnabled()
							3. clear()						3. getTagname()						3. isSelected()
							4. sendKeys()					4. getCssValue()
															5. getSize()
															6. getLocation()
															7. getRect()
 

							click() - used to perfrom return action -- return void
						   submit() - used to perform click action -- return void
							          AN=AV type = submit -- it should be a child of form tag
						 sendKeys()	- used to enter the daya inside the text field
						              return type is void
						    clear() - used to clear the content which is present inside the text field
						              return type is void
						               
						              Program: Action.java
						              
				----------------Program: Day8Actions------------------------------		              
						             
						    
						  getText() - used to capture the text -- return type is string
						     		  WE.getText();
						     		  
						     		 
					----------------Program: Day8GetText------------------------------		              
							          



	  
	  
	  
	 */

}
