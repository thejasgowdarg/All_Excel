package pages;

import java.awt.Desktop.Action;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Base;

public class BranchPage extends Base{
	
	@FindBy(xpath = "//input[@id='txtSearch']")
	WebElement searchfiled;
	
	@FindBy(xpath = "//input[@id='imgSearch']")
	WebElement searchicon;
	
	@FindBy(xpath = "//option[@value='1678']")
	WebElement branchclick;
	
	@FindBy(xpath = "//input[@id='btnSelect']")
	WebElement selectbtn;
	
	public BranchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void branch() throws InterruptedException {
		searchfiled.sendKeys("8010");
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.keyDown(Keys.TAB).click(searchicon);
		Thread.sleep(2000);
		branchclick.click();
		Thread.sleep(2000);
		selectbtn.click();
		Thread.sleep(2000);
	}

}
