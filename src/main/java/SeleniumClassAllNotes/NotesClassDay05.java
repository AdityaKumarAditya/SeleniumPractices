package SeleniumClassAllNotes;

public class NotesClassDay05 {
	
	/*
	 	Search Context:	
	 	
	 		1. findElement(By by): - it helps us	 to locate one element at a time
	 							   - it takes By as an Argument
	 							   - Return type is WebElement[Interface in Selenium]
	 							   - EX:  if there are 100 matching element, findElement will only return the 1st matching element
	 	 	     			   	   - if findElement() is unable to find the web element it will throw NoSuchElementException 
	 							
	 	   2. findElements(By by): - it helps us to locate multiple web elements at a time
	 							   - it takes by as an argument
	 							   - Return type is list<WebElements>
	 		   				       - EX: is there are 100 matching element, findElements will return all the 100 matching elements
	 					   		   - if findElements() is unable to find the web element it will return empty list or list with size 0
	 						   						   
	 					   
	 		     			   By: - it is an abstract class in selenium
	 			 		       	   - we have 8 static methods
	 						   	     1. id(String)
	 						   		 2. name(String)
	 						   		 3. classname(String) - not widely used
	 						   		 4. tagname(String)   - not widely used
	 						   		 5. linkText(String)
	 						   		 6. PartialLinkText(String)
	 						   		 7. CSS selector(String)
	 						   		 8. Xpath(String)
	 						   					
	 			   	      locators: - locators are used to locate the webelements in the web page
	 						   			     
	 						    	  direct locators				Expression				Relative locator
	 						   			1. id						1. CSS selector					
	 						   			2. name						2. Xpath
	 						   			3. link text
	 						   			4. partial link text
	 						   			5. class name
	 						   			6. tag name
	 						   			 			 		
	 				1. 	id locator: - it is the first priority
	 					 			- it is unique in nature
	 						   		- id is comparatively faster to locate
	 						   						   
	 						   		- driver.findElement(by.id("String"));
	 						   						   
	 				2.  name locator: - it is the second priority
	 						   				 
	 		    ----------------------Program: Day5Id--------------------------------------------
	 						   			      
	 			    3.  LinkText(): - the element which is developed using <a> anchor tag
	 						   		- the text which is present between <a> ... <a>
	 			
	 			----------------------Program: Day5LinkText--------------------------------------------			   			  			 
	 						   			  			 
	          4. PartialLinkText(): - the text should be present between the anchor text <a>  .. <a>
	 			      			    - But the text is lengthy and difficult to copy OR if the text is dynamic(no consistent)
	 						   			  
	 			----------------------Program: Day5PartialLinkText--------------------------------------------					   						   
	  
	  
	 */

}
