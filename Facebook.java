package org.maventest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	public static void main(String[] args) throws IOException, InterruptedException {
		File f=new File("C:\\Users\\hp\\eclipse-workspace\\maventest\\src\\test\\resources\\TestData\\Course.xlsx");
		FileInputStream fi=new FileInputStream(f);
		Workbook w =new  XSSFWorkbook(fi);
		String scv = w.getSheet("FBLogin").getRow(1).getCell(0).getStringCellValue();
		String scvp= w.getSheet("FBLogin").getRow(1).getCell(1).getStringCellValue();
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys(scv);
		driver.findElement(By.id("pass")).sendKeys(scvp);
		WebElement btnlogin = driver.findElement(By.xpath("//button[text()='Log in']"));
		String text = btnlogin.getText();
		System.out.println(text);
		btnlogin.click();
		Thread.sleep(3000);
	}

}
