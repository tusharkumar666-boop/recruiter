package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;


import pageobjects.BaseClass;
import pageobjects.Loginpage;

public class LoginTest extends BaseClass{
	
	
	@Test(priority=5)
	public void verifyLoginwithValidCreds() throws InterruptedException
	{
	Loginpage lp=new Loginpage(driver);
	
		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("validpassword"));
		lp.btn();
		lp.btnnext();
		Thread.sleep(5000);
		lp.btnskip();
		
		String heading=lp.getheading();
		System.out.println("Dashboard heading is " + heading);
		Assert.assertTrue(heading.contains("Counsellor"));
		}
		
	
	
	
	// Negative Test - Invalid Password
	@Test(priority=4)
	public void verifyLoginWithInvalidPassword()
	{
		Loginpage lp=new Loginpage(driver);
		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("invalidpassword"));
		lp.btn();
		Assert.assertEquals(lp.getErrorMessage(),"These credentials do not match our records.");
	}
	
	
	//Negative Test - Invalid email
	@Test(priority=3)
	public void verifyLoginWithInvalidEmail()
	{
	Loginpage lp=new Loginpage(driver);
	lp.fieldemail(p.getProperty("invalidemail"));
	lp.fieldpwd(p.getProperty("validpassword"));
	lp.btn();
	Assert.assertEquals(lp.getErrorMessage(),"These credentials do not match our records.");

	}
	
	@Test(priority=2)
	public void verifyLoginWithInvalidCreds()
	{
		Loginpage lp=new Loginpage(driver);
		lp.fieldemail(p.getProperty("invalidemail"));
		lp.fieldpwd(p.getProperty("invalidpassword"));
		lp.btn();
		Assert.assertEquals(lp.getErrorMessage(),"These credentials do not match our records.");

	}
	
	@Test(priority=1)
	public void verifyLoginWithemptyFields()
	{
		Loginpage lp=new Loginpage(driver);
		lp.fieldemail("");
		lp.fieldpwd("");
		lp.btn();
		
	}
	
	
}



