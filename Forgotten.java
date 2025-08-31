package org.maventest;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Forgotten extends BaseClass{
	public Forgotten() {
		
		PageFactory.initElements(driver,this);
	}
//	@FindBy(linkText="Forgotten password?")
	private WebElement forgotten;
	public WebElement getForgotten() {
		
		return forgotten;
	}

	@FindBy(name="email")
	private WebElement Email;

	public WebElement getEmail() {
		
		return Email;
	}

	


}
