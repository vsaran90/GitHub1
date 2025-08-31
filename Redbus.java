package org.maventest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Redbus extends BaseClass{
	
	
		
	@BeforeClass
	public void beforeClass()
	{
		browserlaunch("chrome");
		launchurl("https://www.redbus.in/");
		maximize();
	}
	@Test
		
	public void test() throws InterruptedException {
		click(elementFind("xpath", "//div[text()='Account']"));
		Thread.sleep(2000);
		click(elementFind("xpath","//button[contains(text(),'Log in')]"));
		Thread.sleep(3000);

		WebElement mobile = driver.findElement(By.xpath("//input[@type='text']"));
		mobile.sendKeys("9790346388");
	
	}

		}

		

		
	
	

	

	
	


