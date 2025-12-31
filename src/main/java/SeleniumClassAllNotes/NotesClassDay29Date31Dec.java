package SeleniumClassAllNotes;

public class NotesClassDay29Date31Dec {
	/*
	 			
	 			Parallel Testing:- executing the test case parallel
	 							 - to achieve this we have to create a suit
	 			
	 							   same sample code files, select both file(Day28BatchExecutionSample130Dec, Day28BatchExecutionSample230Dec) then create a suit 
		 						   1. create 2 classes and select both from the package
								   2. Right click then select convert to test NG from Test NG  edit the name in the location as ParallelTesting
								   3. Now from TestScriptData folder and select the file 
								   4. Now open the XML, and edit <test thread-count="5" name="Test"> with parallel="classes"
								   5. right click and run as one test NG suit.
								   
								   
				Group Execution:- executing the test classes which belong to a particular group
									@Test(group="Smoke")
									
									1. create sample test classes
									2. edit @Test(groups="smoke") in all the class files
									3. in some file @Test(group="regression") can be added
									3. select all 4 test classes > convert to TestNG> name it and save it
									4. Open XML file > change in the syntax after name="Test"
											<groups>
											<run>
											<include name="smoke"></include>
											
											</run>
											</groups>
											
									5. run the script
									
									
				Framework:	- It is a collection of reusable components where one driver file (.xml) will take care of the entire execution without any manual intervention
							- Collection of reusable components that make automation development execution and modification easier and faster.
							- it is a set of instruction followed by any organization to make automation easier
							
							- src/main/java, src/test/java, screenshot, TestScriptData, configData -- all comes under framework
							
	 						Advantages of framework: - Test script development is easier and faster because of reusability
	 												 - Modification and maintenance is easier because of external  resources
	 												 - POM design pattern is best suited for agile model 
	 												 - We can take screenshots automatically whenever a script is failed
	 												 - Accurate reports generation
	 												 - Test scripts can be reused for every build (if not many changes in next build)
	 												 - we can do batch, parallel, group execution
	 												 
	 												 
	 					 Disadvantages of framework: - Programming hands on should be well versed
	 					 							 - Initial time taken to develop a framework is high. 
	 					 							 
	 					 		phases of framework: - 1. Design phase
	 					 		   					   2. Implementation
	 					 							   3. Execution
	 					 							   
	 					 							   
	 					 							   
	 		    GitHub: it is a source/version control tool
	 					 			
	 					 	GitHub - it is a decentralized cloud based repository where we can store out source code in one place and it can be used by the entire team. 
								   - Developers           ---> use Github to maintain the source code. 
								   - Manual Test Engg     ---> to maintain the particular test cases
								   - Automation Test Engg ---> to maintain the entire framework
								   - DevOps Engineer      ---> to maintain the build.
	 					  
	 					    There are 2 software in Git
	 					     		    |
	 					     ------------------------
	 						|						|
	 					GitHub					Git Client							
	 
	 					
	 				Advantages of GitHub: - As it is cloud based, we do not need for maintenance team
	 									  - Pay rent for what we use
	 									  - Since it is cloud based, it is not physically present but virtually
	 									  - Accesss anytime, anywhere
	 									  
	 			
	 				Jenkins:- CI/CD - Build automation tool
	 						- Continuous Integrations
	 						- Continuous Development
	 						- Continuous Delivery
	 						- Continuous Deployment
	 						
	 						Scheduling purpose
	 						- On demand
	 						- On schedule
	 						- Poll SCM
	 						
	 				Maven: - it is called as a build management tool/build testing tool
	 					   - convert the source code into executable file to deploy it to the testing env
	 					   
	 					   Maven Build life cycle --> commands
	 					   1. mvn validate
	 					   2. mvn compile
	 					   3. mvn test
	 					   
	 					   
	 					   with the help of these commands we can check for the compilation and integration issues between builds. 
	 					   
	 					  Maven Prject
	 					  	- src/main/java ---> POM, generic  utilities
	 					  	- src/test/java ---> writing test scripts
	 					  	- src/test/resources ---> Properties, excel file
	 					  	- POM.xml ---> store dependencies
	 					  	
	 					  	Advantages of Maven
	 					  	1. Check Integration and compilation issues
	 					  	2. Used to handle the dependencies
	 					  	3. it provides folder structure
	 					  	4. Upgrading dependencies/version is easy
	 					  	5. Easy to create a framework
	 						
	 
	 
	 
	 
	 
	 
	 */

}
