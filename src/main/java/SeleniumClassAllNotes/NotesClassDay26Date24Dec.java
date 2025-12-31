package SeleniumClassAllNotes;

public class NotesClassDay26Date24Dec {

		/* Test NG   - Test Next Generation
		 			 - 3rd party tool and also an open source tool
		 			 
		 			 - Test NG is a unit testing framework tool used by developers  to do unit testing. 
		 			 - we as automation test engineer use test NG for
		 			 
		 			 1. Batch Execution
		 			 2. Parallel execution
		 			 3. Group Execution
		 			 4. Report generation
		 			 5. Assertion
		 			 6. Cross Browser testing
		 			 
		 			 
		 			 1. Batch Execution:  within a single click all test cases are executed one after the other
		 			 
		 			 2. Parallel Execution: All Test cases are executed simultaneously, hence we can save time
		 			 
		 			 3. Group Execution: We will be dividing Test cases based on a group and after that test cases will get executed group wise
		 			 
		 			 4. Report Generation: We will get the execution report after execution is completed successfully. 
		 			 			|			
		 			 			|--------> index.html 				
		 			 			|--------> report.html
		 			 			
		 			 5. Assertion: it is used to validated critical checkpoints
		 			 
		 			 6. Cross browser testing: testing in different browsers. 
		 
		 
		 			 	In TestNG, we will be having all the methods as
		 			 	1. it must be non static
		 			 	2. Return type will be void 
		 			 	3. Access modifier should always be public
		 			 	
		 			 	public void add()
		 			 	
		 			 	
		 			 	Rules of TestNG
		 			 	1. Instead of using main method we use @Test
		 			 	2. Instead of writing print statement - we will be using  Reporter.log()
		 			 		
		 			 		syso("abce")   console --> no output in report
		 			 		Report.log("abced")  no console --> Report
		 			 		Reporter.log("abcd", true) -- output will be on both in cosole and report 
		 			
		 					@ -> it is a java template which is used to communicate to the JRE, complier and end user
		 						 
		 						 @test -> core annotation
		 						 
		 						 @test
		 						 public void a1(){
		 						 	//test steps
		 						 	// Reporter.log("a1", true);
		 						 }
		 						 
		 				Helper Attributes/Annotations Attributes
		 				
		 				They are going to help from an execution perspective
		 				1. Priority
		 				2. invocation count
		 				3. Thread pool size
		 				4. Enabled
		 				5. Depends on
		 				6. data Providers
		 				7. Parameters
		 				
		 				Priority:- it is used to decide order of execution
		 						 - default value is 0
		 						 - we can give +ve or -ve values 
		 						 - Priority is same, we go for alphabetical order
		 						 
		 		
		 	--------------------Prog: Day26PriorityExecution25Dec----------------------------
		 	
		 	
		 			
		 			Invocation Count:- it is used to execute the same testcase multiple times using the same test data
		 							 - default value is 1
		 							 - in case IC=0, skip Test case
		 							 
 			--------------------Prog: Day26InvoationCount24Dec -----------------------
		 	
		 	
		 				
		 			
		 
		 */
}
