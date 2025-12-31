package SeleniumClassAllNotes;

public class NotesClassDay24Date22Dec {
	
	/*
	 
	 		Excel: to store the test script data
	 		
	 		Advantage: 1. Maintenance and modification is easy
	 				   2. organized manner
	 				   3. no need to remember they key
	 				   4. we can store huge amount of data
	 				   
	 	    Disadvantage: 1. bit slower compared to file
	 	    			  2. HEavy weight(3rd party tool used Apache POI)
	 	    			  
	 	    			  
	 	    			  Excel follow a bottom up approach
	 	    			  
	 	    	
	 	    	Class diagram of Apache POI
	 	    	
	 	    	
	 	    	WorkBookFactory<C> --------------> create(open in read mode)
	 	    							   		|
	 	    				              		| 
	 	    				       _____________|
	 	    	                  |
	 	    	                  V
	 	    	             Workbook<I> |--------> Write()
	 	    	                         |--------> close()
	 	    	                         |--------> getSheet()
	 	    	                         |
	 				           __________|
	 						  |
	 						  V
	 					  Sheet<I>  |--------------> getLastRowNum()
	 					            |--------------> getRow()
	 					            |
	 					        ____|
	 						   |
	 						   V
	 					     Row<I>	|--------------> getLastCellNum()
	 					            |--------------> CreateCell()
	 					            |--------------> getCell()
	 					            |
	 					    ________|
	 					   |
	 					   V
	 					  Cell<I>   | -------------> getStringCellValue()
	 					         	| -------------> getNumericalCellValue()
	 					         	
	 					         	
	 					
	 
	 
	 		How to read data from Excel (Data driven testing)
	 		
	 		Step1. Create object of Java representation file
	 				
	 			   FileInputStream fis = new FileInputStream();
	 	    
	 	    Step2. Open excel in a read mode
	 	    	 	
	 	    	   Workbook wb = WorkbookFactory.create(fis);
	 	    	   
	 	    Step3. get the control of sheet
	 	          
	 	           Sheet sh = wb.getSheet("SheetName");
	 	     
	 	    Step4. get the control of row
	 	           
	 	           Row r1 = sh.getRow(int Row);
	 	    
	 	    Step5. get the control of cell
	 	    
	 	    	   Cell c1 = r1.getCell(cell no);
	 	    	   
	 	    Step6. read data from cell
	 	    		
	 	    	   String data = c1.getStringCellValue();
	 	    	   
	 	    Step7. Close workbook
	 	    		
	 	    	   wb.close();
	 	    
	 	    	   
	 -----------------Prog: Day24ReadDataFromExcel22Dec ------------------------
	 
	 
	 
	 
	 
	 
	 
	 */

}
