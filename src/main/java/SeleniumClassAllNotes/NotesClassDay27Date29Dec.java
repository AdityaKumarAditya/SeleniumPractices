package SeleniumClassAllNotes;

public class NotesClassDay27Date29Dec {
	/*
	 		Thread Pool Size:- It is used to execute the same test case multiple times using same data simulation
	 						 - Invocation count is mandatory
	 						 - Default value is 0
	 		
	 	-------------Prog: Day27ThreadPoolSize29Dec --------------------
	 	
	 	
	 		Enabled:- it is used to skip test cases
	 				- either true or false
	 				- False --> TC wil be skipped
	 				- Default is true
	 				
	 	-----------------Prog: Day27Enabled29Dec-----------------
	 	
	 		
	 		Depends On Method:- it is used whenever there is a dependencies in between method
	 						  - add to cart
	 						  - update cart
	 						  - remove from cart
	 		
	 		
	 	----------------Prog: Day27DependsOnMethod29Dec -----------------
	 	
	 	
	 		Assertions: - used to validate the critical checkpoint of the test case
	 					- reduce the no of lines
	 					assertions can fail the test case
	 						
	 											|
				  			-------------------------------------
	 			  		    |									|
	 					Hard Assert							 Soft Assert
	 					
	 				  Assert-class							 SoftAssert-class
	 				  
	 				|1. assertEquals()						1. 1. assertEquals()|
					|2. assertNotEquals()					2. assertNotEquals()|
	 				|3. assertTrue()						3. assertTrue()		|
Static Methods		|4. assertFalse()						4. assertFalse()	|		Non Statics
	 				|5. assertNull()						5. assertNull()		|
	 				|6. assertNotNull()						6. assertNotNull()	|
	 				|										7. assertAll()		|
	 				|															|
	 			
	 			-------------------------Prog: Day27HardAssert29Dec ------------------------
	 			
	 	
	 	Hard Assert:- it stops the execution when assertion fails, when hard assert fails, TestNG will mark the steps as failure and will not
	 	 				continue with the execution
	 	 				
	 	 			- Assert.assertEquals()
	 	 
	 	
	 	Soft Assert: - it allows the test to continue executing eventhough assertions fails
	 	             - whenever soft assert fails, it will record the failure but will not stop the execution 
	 	             - at the end of the test we can call assertAll() to collect failures
	 	             
	 	             
	 	             SoftAssert soft = new SoftAssert();
	 	             soft.assertEquals();
	 	             soft.assertAll();
	 	             
	 	      
	 	     -------------Prog: Day27SoftAssert29Dec ------------------
	 				
	 
	 
	 
	 
	 */

}
