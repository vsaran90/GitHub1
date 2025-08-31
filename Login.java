package org.maventest;

import java.io.IOException;

import org.manage.PageManager;
import org.openqa.selenium.WebElement;
import org.pom.FacebookLogin;

public class Login extends BaseClass {
	static String path="C:\\Users\\hp\\eclipse-workspace\\maventest\\src\\test\\resources\\TestData\\TestDoc.xlsx";
	public static void main(String[] args) throws IOException {
		browserlaunch("chrome");
		maximize();
		launchurl("https://www.facebook.com/");
		
		PageManager p=PageManager.getPageManager();
		FacebookLogin f=p.getFacebookLogin();
		String data=excelRead(path,"TestSheet", 1, 0);
		WebElement userName = f.getUserName();
		sendText(userName,data);
		
		WebElement passWord = f.getPassWord();

		String data1=excelRead(path,"TestSheet", 1, 1);
		
		sendText(passWord, data1);
		
		
		//click(f.getLogin());
	
	click(elementFind("linkText", "Forgotten password?"));
	Forgotten fo=p.getForgotten();
		WebElement email=fo.getEmail();
		sendText(email,"pjvenkat25");
		
	}
}
