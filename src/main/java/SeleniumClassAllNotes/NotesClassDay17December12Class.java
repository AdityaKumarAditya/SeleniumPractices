package SeleniumClassAllNotes;

public class NotesClassDay17December12Class {
			/*
			 	 Implicit Wait: - it works on 2 methods
			 	                - findElement() - return type is WebElement
			 	                - findElements () - return type is list<WebElement>
			 	                
			 	                  -----------------
			 	                  |	findElement()  |
			 	                  |	findElements() |<------------------------------------------------
			 	                  -----------------													|
			 	                           |														|	
			 	                           |														|	
			 	                           |														|
			 	                           V														|
			 	                   Element is present --------> Implicit Wait --------------> Polling Time
			 	                           |						(15Sec)							(0.5 sec)
			 	                           |True					   |
			 	                           |						   |
			 	                           V						   |
			 	                       WebELement					   V
			 	                     list<WebElement>  			NoSuchElementException
			 	                     								EmptyList
			 	                     
			 	                     
			 	                1- When Selenium command gets executed with findElement or findElements it will check whether the element
			 	                   is present or not
			 	                   
			 	                2- if element is present it will continue with the execution
			 	                
			 	                3- it element is not present it will check for the implicit time provided
			 	                
			 	                4- if the implicit time is available it will wait for 0.5 sec which is called as polling time
			 	                
			 	                5- then it will continue to execute till the element is loaded
			 	                
			 	             - Syntax:
			 	                        driver.manage().timeouts().implicitWait(Duration.ofSeconds(10)) - 3rd line of code always
			 	                
			 	
			 	            -----------------Prog: Day17ImplicitWait12DecClass -----------------------------------------
			 	                
			 	ExplicitWait: - works on the basis of condition
			 				  - Only if webElement is present at certain location the only the code will be executed otherwise it will not
			 				  - For Example: If I sit on the first seat of the bus then only the bus will start the journey otherwise no
			 				  
			 				  - Syntax:
			 				  			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Time in seconds));
			 				  			wait.until(ExpectedConditions.condition(locator));
			 				  			
			 				  		
			 				  		Condition  <-------------------------------------------
			 				  			|												  |
			 				  			|												  |
			 				  			|												  |
			 				  			V												  |
			 				  					 False
			 				  		Satisfied ------------> ExplicitWait -----------> Polling Time
			 				  									10Sec					0.5Sec
			 				  			|						 |
			 				  			|True					 |
			 				  			V						 V
			 	                
			 	                     
			 	    ------------------Prog: Day17ExplicitWait12DecClass     ------------------
			 	    
			 	             
			 	   FluentWait: - 1. it is similar to explicit wait
			 	               - used to customize the polling time
			 	               
			 	              Syntax:
			 	                      - FluentWait wait = new FluentWait(driver)
			 	                        wait.pollingEvery(Duration.OfSeconds(1))
			 	                        wait.withTimeOut(Duration.ofSeconds(10))
			 	                        wait.until(ExpectedConditions.condition(locator))
			 	                        
			 	   
			 	  ----------------------------- Prog: Day17FLuentWait12DecClass-------------------------------
			 	                     
			 	                     
			 	                     
			 	                     
			 	                     
			 	                     
			 	                     
			 */

}
