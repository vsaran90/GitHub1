package org.maventest;



import org.openqa.selenium.By;
import org.testng.annotations.Test;


public class Flipkart extends BaseClass {
	
	@Test	
		public static void test1() {
		browserlaunch("chrome");
		launchurl("https://www.flipkart.com/");
		maximize();
		click(elementFind("xpath","//a[@href='/account/login?ret=/']"));

		driver.findElement(By.xpath("//input[contains(@class,'r4vIwl BV+Dqf')]")).sendKeys("9790346388");
		//click(elementFind("xpath","//button[text()='Request OTP']"));
		System.out.println("Chrome browser Executed Successfully");
		}
		
		@Test
		public void test2() {
			browserlaunch("edge");
			launchurl("https://www.flipkart.com/");
			maximize();
			click(elementFind("xpath","//a[@href='/account/login?ret=/']"));

			driver.findElement(By.xpath("//input[contains(@class,'r4vIwl BV+Dqf')]")).sendKeys("9790346388");
			//click(elementFind("xpath","//button[text()='Request OTP']"));
			System.out.println("Edge browser Executed Successfully");
		}
		

		@Test
		public void test3() {
			browserlaunch("firefox");
			launchurl("https://www.flipkart.com/");
			maximize();
			click(elementFind("xpath","//a[@href='/account/login?ret=/']"));

			driver.findElement(By.xpath("//input[contains(@class,'r4vIwl BV+Dqf')]")).sendKeys("9790346388");
			//click(elementFind("xpath","//button[text()='Request OTP']"));
			System.out.println("Firefox browser Executed Successfully");
		}

}
