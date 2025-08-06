package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base;
import pages.BranchPage;
import pages.LoginPage;
import util.utilities;

public class BranchPageTest extends Base{
	
	public LoginPage lgn;
	public utilities util;
    public BranchPage bps;
    public String sheetname="Sheet1";
	
	BranchPageTest(){
		super();
	}
	
	@BeforeMethod
	public void setup() throws Exception {
		launchBrowser();
		util= new utilities();
		bps=new BranchPage();
		lgn.login();
		
	}
	
	
	@Test
	public void branch() throws Exception {
		bps.branch();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.close();
	}

}
