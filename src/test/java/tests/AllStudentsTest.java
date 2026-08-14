package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.AllStudentsPage;
import pages.LoginPage;

public class AllStudentsTest extends BaseClass {

	@Test
	public void firststudent() throws InterruptedException {
		LoginPage lp = new LoginPage(driver);

		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("validpassword"));
		lp.btn();
		lp.btnnext();
		lp.btnskip();
		Thread.sleep(3000);

		AllStudentsPage sp = new AllStudentsPage(driver);
		sp.studentstitle();
		Thread.sleep(5000);
		sp.studentdrop();
		sp.firststudent();

	}

}
