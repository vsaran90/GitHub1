package org.maventest;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Greens {
	WebDriver driver;
	@BeforeClass
	public void beforeClass() {
		driver=new ChromeDriver();
	}
	@Test
	public void test() {
		
		driver.get("https://www.greenstechnologys.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println(title);
		Assert.assertTrue(title.contains("Greens Technology"), "Title verification failed.");
		
	}
	
	

}
