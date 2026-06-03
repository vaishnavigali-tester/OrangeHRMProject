package testcases;

import org.testng.annotations.Test;

import base.BaseClass;
import page.LoginPage;

public class LoginTest extends BaseClass {
	
	@Test
	public void loginOrangeHRM()throws InterruptedException{
		
		LoginPage lp=new LoginPage(driver);
		
		lp.enterUsername();
		lp.enterPassword();
		lp.clickLogin();
		
		Thread.sleep(3000);
		
		System.out.println("Login successful");
	}

		
}
