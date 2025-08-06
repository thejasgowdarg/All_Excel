package tests;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;
import util.utilities;

public class LoginPageTest extends Base{
	
	
	public LoginPage lgn;
	public utilities util;
    public String sheetname="Sheet1";
	
	LoginPageTest(){
		super();
	}
	@BeforeMethod
	public void SetUp() {
		launchBrowser();
		lgn=new LoginPage();
		util=new utilities();
		
	}
//	@DataProvider(name="getexceltestdata")
//	public Object[][] getexceltestdata(){
//		Object data[][]=util.excelData(sheetname);
//		return data;
//	}
	@Test( )
	public void login() throws Exception {
		lgn.login();
		Thread.sleep(2000);
//		String actualTitle=driver.getTitle();
//		String expectedTitle="Welcome to SaralTDS Web";
//		Assert.assertEquals(actualTitle, expectedTitle);
 }
	@AfterMethod
	public void tearDown() {
		driver.close();
	}

}
	


