package partC;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.poi.ss.usermodel.Row; 

public class Day24ReadDataFromExcel22Dec {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		// NOTE: before we read data from excel we need to create a folder and paste Excel file. add user name and password in the file
		//       then add the path of the file and proceed with further steps
	 		 
		//	     NOW - we need Apache POI so add dependencies in POM.xml file, save it and update Maven project. then only we will be
		//				Able to proceed further.       
		
		
		//Reading data from Excel file
		
		// Open Excel → Load Workbook → Select Sheet → Select Row → Read Cells
		
		FileInputStream fis = new FileInputStream("./TestScriptData/ExcelData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
		String UN = row.getCell(0).getStringCellValue();
		String PW = row.getCell(1).getStringCellValue();
		
		WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.name("username")).sendKeys(UN);
		driver.findElement(By.name("password")).sendKeys(PW);
		
		wb.close();
		fis.close();
		driver.close();
		
		

	}

}
