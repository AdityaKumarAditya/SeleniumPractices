package SeleniumClassAllNotes;

public class NotesClassDay23Date19Dec {
	
	/* Data Driven testing
	 
	 							User Name      Password 
	 							
	 							
	 							when there is a scenario to login with the same credentials in multiple classes
	 							Reading the data from an external resource and writing the script based on it is called as data driven testing
	 							
	 							Never hardcore the data
	 							
   Why data driven testing
	 							1. Avoid hardcoding of data
	 							2. maintenance and modification is easy
	 							3. write US and Pass in one class and call them in each class
	 							4. We can run the scripts with multiple sets of data
	 							5. we can write the test data prior to test execution
	 							6. cross browser testing is possible
	 							
	 							
	 							External Resources
	 							1. Properties file
	 							2. Excel file
	 							3. Json File
	 							4. XML file
	 							5. Database (SQL, NoSQL, MongoDB)
	 							6. CMD line
	 							
	 							Data: 2 types 
	 									/\
	 								   /  \
	 							      /    \
	 							     /      \
	 	                  Common data        TestScript Data
	 	                  Data which is				 Data which is specific to 
	 	                  specific to the			 the particular scenario
	 	                  Whole application
	 	                  URL, Browser, UN
	 	                  
	 	     
	 	Properties File:  it is a java configuration file which is used to store common data
	 	                  which is called as Properties class in Java
	 	                  
	 	                  Using this we can read data from properties file
	 	                  
	 	                  
	 	                  How to write data in properties file
	 	                  1. Open Notepad
	 	                  2. Store common data in the form of key value pair
	 	                  3. key value pair must be separated by : or space
	 	                  4. Save the notepad using properties extension
	 	                  
	 	                  
	 	                  How to read the data from properties file
	 	                  1. Create object of Java representation file
	 	                  		
	 	                  		FileInputSteam fis = new FileInputStream("Path");
	 	                  
	 	                  2. create object of properties
	 	                        
	 	                        Properties prop = new Properties();
	 	                  		
	 	                  3. Load all the keys
	 	                        
	 	                        prop.load(fis);
	 	                  
	 	                  4. Read the data
	 	                        
	 	                        prop.getProperty("UN");
	 	                        
	 	                  
	 	    -------------------Prog: Day23ReadData19Dec-----------------------
	 	    
	 	    advantage: 	  1. light weight
	 	                  2. Easy to read and there is not syntax
	 	                  3. Reading data is faster (no need of third party tool)
	 	                  
	 	Disadvantages:    1. only one key value paid can be stores
	 					  2. Key must be unique
	 					  3. reads data in the form of string
	 					  4. need to remember all the keys
	 					  
	 	                  
	 	                  
	 	                  
	 	                  
	 							
	 
	 */

}
