package SeleniumClassAllNotes;

public class NotesClassDay25Date23Dec {
	/*
	 
	 	How to write back the data to Excel
	 	
	 	Step1: create java representation object of physical file
	 	       		FileInputStream fis = new FileInputStream();
	 	
	 	Step2: open workbook in read mode 
	 			  	Workbook wb = WorkbookFactory.create(fis);
	 			
	 	Step3: get the control of sheet
	 	 			Sheet sh = wb.getSheet("SheetName");
	 			
	 	Step4: get the control of row
	 	 			Row row = sh.getRow(row num);

		Step5: Instead of getCell() we will call create cell()
					Cell cell = row.createCell(Index);
				
		Step6: specify the cell type and cell value
					cell.setcellType(cellType.String);
					cell.setCellvalue("value");
				
		Step7: Open the workbook in write mode
					FileOutputStream fos = new FileOutputStream("Path");
				
		Step8: save the data
					wb.write(fos);
				
		Step9: close the workbook
					wb.close();
				
	-------------------Prog: Day25WriteDataToExcel23Dec---------------------			

	Object Repository: - it is a centralized location where we store all the web elements 
					   - never hardcode the webelement
					   
					   Advantage of Object repository
					   - reusability of webelement
					   - modification is easy
					   - maintenance is easy
					   - Code optimization
					   - script development is faster
	
	Page Object model  - Java Design pattern which is used to develop object repository in java classes
					   - Advantge:
					   - Well Organized structure
					   - Auto-healing is possible
					   - it handles staleElementReferenceException

	 				   - instead of writing driver.findElement() we will be using
	 				     @findby - Annotation
	 				     Page.Factory.initElement(driver,this)
	 				     
	 				     Rules of POM
	 				     1. number of web pages = number of classes
	 					 2. Number of WebElements = Number of Reference Variable
	 					 3. Always set them as private
	 					 4. Access them using getters method
	 					 5. Make use of a class called as PageFactory
	 					 
	 					 
	 					Write it in Src/main/java
	 					
	 		--------------Prog: Day25POMIntagramUser -------------------------
	 		
	 		
	 		--------------Prog: Day25Task1StakeException23Dec------------------
	 					
	 */

}
