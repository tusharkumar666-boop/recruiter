package testcases;

import org.testng.annotations.Test;


import pageobjects.BaseClass;
import pageobjects.Loginpage;

public class LoginTest extends BaseClass{
	
	
	@Test(priority=1)
	public void verifyLoginwithValidCreds() throws InterruptedException
	{
	Loginpage lp=new Loginpage(driver);
	
		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("validpassword"));
		lp.btn();
		lp.btnnext();
		lp.btnskip();
		String heading=lp.getheading();
		System.out.println("Dashboard heading is " + heading);
		}
		
	
	
	
	// Negative Test - Invalid Password
	@Test(priority=4)
	public void verifyLoginWithInvalidPassword()
	{
		Loginpage lp=new Loginpage(driver);
		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("invalidpassword"));
		lp.btn();
	}
	
	
	//Negative Test - Invalid email
	@Test(priority=2)
	public void verifyLoginWithInvalidEmail()
	{
	Loginpage lp=new Loginpage(driver);
	lp.fieldemail(p.getProperty("invalidemail"));
	lp.fieldpwd(p.getProperty("validpassword"));
	lp.btn();
	}
	
	@Test(priority=3)
	public void verifyLoginWithInvalidCreds()
	{
		Loginpage lp=new Loginpage(driver);
		lp.fieldemail(p.getProperty("invalidemail"));
		lp.fieldpwd(p.getProperty("invalidpassword"));
		lp.btn();
	}
	
	
}



