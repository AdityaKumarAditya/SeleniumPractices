package SeleniumClassAllNotes;

public class NotesClassDay11 {
	
	/*
	 		Keyboard stroke handling: 2 handle the keyboard actions we have 2 approaches
	 								 - by using keys class
	 								 - by using robot class
	 								 
	 								By using keys class - a special class in selenium to handle keyboard actions
	 								- used in sendkeys()
	 								
	 								Scenario: Navigate to instagram
	 										  enter the user name with the help of keys class
	 										  enter the same name in the password field
	 								
	 								-------------------Program: Day11Keyboard_Tab_Down Instagram-----------------------
	 								EX:2 
	 								-------------------Program: Day11Keyboard_Tsb_Down_FaceBook-----------------------
	 								Task1
	 								-------------------Program: Day11Keyboard_Tab_Down_TaskCopyPaste-----------------------
	 			
	 		
	 		Robot class:- it is a special class present in java.awt.package
	 					- handle keyboard actions
	 					- create an object for robot class
	 					- there are 2 non static methods in robot class
	 					  1. Keypress
	 					  2. KeyRelesse
	 					  
	 					  -------------------Program: Day11RobotClassExample-----------------------
	 					  Task
	 					  -------------------Program: Day11KeyboardActionsTaskFlipkartIphoneSearch-----------------------
	 					  
	 					  
	 		Handling dropdowns/listbox
	 		
	 		** Select Class **
	 		
	 		There are 2 types of dropdown
	 		1. single Select
	 		2. multi select
	 		
	 		there are 4 ways to handle these dropdowns
	 		1. findElement() and findElements()
	 		2. Select Class
	 		3. keyboards
	 		4. Robot Class
	 		
	 		Create the object of Select class
	 		
	 		Select sel = new Select();
	 		
	 		with the help of this reference variable we can call 11 methods
	 		sel.call the methods
	 		1. SelectByIndex(int)
	 		2. SelectByValue(String)
	 		3. SelectByVisibleText(String)
	 		4. deSelectByIndex(Int)
	 		5. deSelectByValue(String)
	 		6. deSleectByVisibleText(String)
	 		7. deSelectAll()
	 		8. getFirstSelectedOption()
	 		9. getAllSelectedOption()
	 		10. isMultiple   -- return type is Boolean
	 		11. getOptions   -- return type is WebElement

	 		
	 					  
	  
	  
	 */

}
