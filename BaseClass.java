package org.maventest;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	public static  WebDriver driver;
	public static  void browserlaunch(String browser) {
	
		switch (browser) {
		case "chrome":
			driver=new ChromeDriver();
		   break;
		case "edge":
			driver=new EdgeDriver();
						break;
		case "firefox":
			driver=new FirefoxDriver();
			break;

		default:
			break;
		}
		

	}
	
	public static  void launchurl(String url) {
		driver.get(url);
			
	}
	static WebElement element;
	public static  WebElement elementFind(String locator,String value) {
		switch (locator) {
		case "id":
			element=driver.findElement(By.id(value));
			break;
		case "name":
			element=driver.findElement(By.name(value));
			break;
		case "xpath":
			element=driver.findElement(By.xpath(value));
			break;
		case "linkText":
			element=driver.findElement(By.linkText(value));
		default:
			break;
		}
		return element;
		
	}
	public static  void sendText(WebElement ref,String value) {
		ref.sendKeys(value);
	}
	public static  void maximize() {
		driver.manage().window().maximize();
	}
	public static String excelRead(String path,String sheetName,int rowNum,int cellNum) throws IOException {
		File f=new File(path);
		FileInputStream fi=new FileInputStream(f);
		Workbook w=new XSSFWorkbook(fi);
		Sheet sheet = w.getSheet(sheetName);
		Row row = sheet.getRow(rowNum);
		Cell cell = row.getCell(cellNum);
		CellType cellType = cell.getCellType();
		String data=null;
		switch (cellType) {
		case STRING:
			data = cell.getStringCellValue();
	       break;
		case NUMERIC:
			boolean isDate = DateUtil.isCellDateFormatted(cell);
			if (isDate) {
				Date dcv = cell.getDateCellValue();
				SimpleDateFormat sdf =new SimpleDateFormat("dd-MM-yyyy");
				data=sdf.format(dcv);
				
			} else {
				double ncv = cell.getNumericCellValue();
				long l=(long) ncv;
				if (ncv==l) {
					data=Long.toString(l);
					} else {
						data=Double.toString(ncv);
						}
							}
         default:
			break;
		}
		return data;
	}
	public static  void click(WebElement ref) {
		ref.click();
	}
	
public  void refresh() {
	driver.navigate().refresh();


}
}
