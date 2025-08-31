package org.maventest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

public class FbUnit extends BaseClass {

    @BeforeClass
    public void bc() {
        browserlaunch("chrome");
        driver.get("https://www.facebook.com/");
    }

    @Test(groups = "email")
    public void test() {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("vsaran90@gmail.com");
        System.out.println("Username Entered Successfully");
    }

    @Test(groups = "password")
    public void test1() {
        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("Rini@123");
        System.out.println("Password Entered Successfully");
    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}







//package org.maventest;
//
//
//import java.io.IOException;
//
//
//import org.manage.PageManager;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.pom.FacebookLogin;
//import org.testng.Assert;
//import org.testng.annotations.*;
//
//
//public class FbUnit extends BaseClass {
	

//	
//	@BeforeClass
//	public  void bc() {
//		
//		browserlaunch("chrome");
//		
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
//	}
//	
//
//	@Test(groups = "email")
//	public void test()  {
//	WebElement email = driver.findElement(By.id("email"));
//	email.sendKeys("vsaran90@gmail.com");
//		System.out.println("Username Entered Successfully");
//	}
//	@Test(groups = "password")
//	public void test1() {
//		WebElement password = driver.findElement(By.id("pass"));
//		password.sendKeys("Rini@123");
//		
//		System.out.println("Password Entered Successfully");
//		//click(f.getLogin());
//	}
//
//	
//		
//	
//	@AfterClass
//	public  void afterClass() {
//		driver.quit();
//	
//		
//	}
//
//	
//}