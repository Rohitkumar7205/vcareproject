package com.crm.vcare.Genericlibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fileutility {
     public String readdatafromproperty(String key) throws IOException {
    	 FileInputStream fis = new FileInputStream(Ipathconcentrans.propertypath);
    	 Properties p = new Properties(); 
    	 p.load(fis);
    	String value = p.getProperty(key);
    	return value;  
     }

	 public String readDataFromExcelStringValue(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		 FileInputStream fis= new FileInputStream(Ipathconcentrans.excelPath);
		 Workbook wk= WorkbookFactory.create(fis);
		 String data= wk.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
				return data;
	 }
	 
	 public String readDataFromExcelnumericValue(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		 FileInputStream fis= new FileInputStream(Ipathconcentrans.excelPath);
		 Workbook wk= WorkbookFactory.create(fis);
		 String data= wk.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
				return data;
	 }
}
