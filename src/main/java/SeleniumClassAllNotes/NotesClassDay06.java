package SeleniumClassAllNotes;

public class NotesClassDay06 {
	
	/*
	 	 5. Classname: - it is used to identify the elements using class attribute
	 				   - least recommended because it is dynamic in nature 
	 				   - classname won't be considered as a locator in selenium
	 				   - attribute value of class name will be alphanumerical in nature
	 				   - when we are trying to use classname as a locator we get an exception -- invalidselectorexception
	 				   		
	 				   		driver.findElement(by.classname(" "));
	 	
	 	 6. Tagname(): - it is used to identity the elements using tagname
	 	        	   - it is not recommanded because multiple elements will be developed using the same tag name
	 	        	   - whenever we want to find the total number of element present using that tag name 
	 	        	  
	 	 ------------------------------Program: Day6TagName -----------------------------------------------------			   		
	 				   		
	 	 CSS Selector: - we need to follow syntax in order to inspect a particular element	
	 	 		   	   - whenever there is no id, name or linkText we go for CSS selector	 
	 	 		   		 Syntax: tagname[AttributeName='attributevalue'];
	 	 		   		         input[type='submit'];
	 	 		   	   
	 	 		   	   - it is unidirectional in nature
	 	 		   	   
	 	 ------------------------------Program: Day6Task1CssSelector -----------------------------------------------------	
	 	 		   	   
	 	 	  
	 	 	    Xpath: 1.  it is multidirectional in nature
	 	 	           2.  xpath by attribute
	 	 	           3.  xpath by text function
	 	 	           4.  xpath by contains
	 	 	           5.  xpath by multiple 	attribute
	 	 	           6.  xpath by surroundings
	 	 	           7.  xpath by access
	 	 	           8.  xpath by indexing
	 	 	           9.  xpath by starts with
	 	 	           10. xpath by ends with 
	 	 	           
	 	 	           
   xpath by attribute:
	 	 	           //tagname[@AttributeName='AttributeValue']
	 	 	           //input[@enterKeyhint='something']
   
    ------------------------------Program: Day6xPathAttribute -----------------------------------------------------	
    
	 
   xpath by text funciton:		//tagname[text()='textvalue'];	 	 		
	 	 		
	 ------------------------------Program: Day6xPathText -----------------------------------------------------	 	 		
	 	 		
	 				   		
	 				   		//input[@enterkeyhint='search']  -- attribute
	 				   		//span[text() = 'Shopping cart'] -- text
	 				   		
	 				   		
	 */

}
