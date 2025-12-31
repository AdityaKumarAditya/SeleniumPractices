package SeleniumClassAllNotes;

public class NotesClassDay16 {
	
	/* 
	 		- using scroll by- can be scrolled n number of times
	 		- using scrollTo- can be scrolled only once. 
	 		
	 		----------------------Prog: Day16ScrollTo----------------------------
	 		
	 		scrollIntoView(Boolean)
	 		
	 		JavaScriptExecutor js = (JavaScriptExecutor) driver;
	 		js.executeScripts("arguments[0], scrollIntoView(boolean)", WE ref")
	 		
	 		js.executeScript("arguments[0].scrollIntoView(true)", germany);
	 		
	 		---------------------Prog: Day16scrollIntoView------------------------------
	 		
	 		
	 		Performing actions on hidden elements
	 		
	 		JavaScriptExecutor js = (JavaScriptExecutor) driver;
	 		js.executeScript("arguments[0].value='msg'", WE ref);
	 		
	 		----------------------Prog: Day16HiddenElements----------------------
	 		
	 		Performing action on disabled elements
	 		
	 		JavaScriptExecutor js = (JavaScriptExecutor) driver;
	 		js.executeScript("argument[0].action", WE ref);
	 		
	 		
	 		----------------------Prog: Day16DisabledElementClick-------------------------------
	 		
	 		Thread.sleep(2000) -  a dumb wait it waits until the waiting time is complete. 
	 		
	 		
	 		Synchronization - the process of matching the selenium speed with the speed of web application, we make use of wait command
	 		
	 		Wait comands:
	 		1. Thread.sleep(2000)
	 		2. Implicit Wait
	 		3. Explicit Wait
	 		4. Fluent Wait
	 		
	 		
	 		
	 		
	 		
	 		
	 */

}
