package testcases;

import org.testng.annotations.Test;

import pageobjects.AllStudentspage;
import pageobjects.BaseClass;
import pageobjects.Loginpage;

public class AllStudents extends BaseClass{
	
	@Test
	public void firststudent() throws InterruptedException
	{
		Loginpage lp = new Loginpage(driver);

	    lp.fieldemail(p.getProperty("validemail"));
	    lp.fieldpwd(p.getProperty("validpassword"));
	    lp.btn();
	    lp.btnnext();
	    lp.btnskip();
	    Thread.sleep(3000);
	    
	    AllStudentspage sp=new AllStudentspage(driver);
	    sp.studentstitle();
	    Thread.sleep(5000);
	    sp.studentdrop();
	    sp.firststudent();
	    
	}

}
