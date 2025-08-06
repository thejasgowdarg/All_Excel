package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Base;

public class LoginPage extends Base{
	
	@FindBy(xpath = "//select[@id=\"ddlFinYear\"]")
	WebElement fenancialyear;
	
	@FindBy(xpath = "//input[@id=\"txtUsername\"]")
	WebElement username;
	
	@FindBy(xpath = "//input[@id=\"txtPassword\"]")
	WebElement password;
	
	@FindBy(xpath = "//input[@id=\"btnLogin\"]")
	WebElement login;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void login() throws Exception {
		fenancialyear.sendKeys("2024-25");
		Thread.sleep(2000);
		username.sendKeys("admin");
		Thread.sleep(2000);
		password.sendKeys("admin@009");
		Thread.sleep(2000);
		login.click();
		Thread.sleep(2000);
		
		
	}

}



