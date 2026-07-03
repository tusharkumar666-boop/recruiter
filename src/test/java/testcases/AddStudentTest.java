package testcases;

import org.testng.annotations.Test;

import pageobjects.AddStudent;
import pageobjects.BaseClass;
import pageobjects.Loginpage;
import utilities.RandomDataGenerator;

public class AddStudentTest extends BaseClass {

	@Test
	public void verifyaddstudentwithvalidcred() throws InterruptedException {
		Loginpage lp = new Loginpage(driver);

		lp.fieldemail(p.getProperty("validemail"));
		lp.fieldpwd(p.getProperty("validpassword"));
		lp.btn();
		lp.btnnext();
		lp.btnskip();
		Thread.sleep(3000);

		AddStudent as = new AddStudent(driver);
//		 for (int i = 1; i <= 5; i++)
//		    {
//		        System.out.println("Creating Student : " + i);

		as.studentadd();
		as.firstname(RandomDataGenerator.randomString());
		as.lastname(RandomDataGenerator.randomString());
		as.clickdropdown();
		as.fieldsearch();
		as.result();
		as.phnumberfield(RandomDataGenerator.randomNumber());
		as.fieldemail(RandomDataGenerator.randomEmail());
		as.cousellornumber(RandomDataGenerator.randomNumber());
		as.svecontinuebtn();
		as.eduhigh();
//		as.highestfield();
		as.educationselect();
		as.enterCompletionDate(p.getProperty("date"));
		as.clickgrading();
		as.gradingdrop();
		as.gradingselect();
		as.clickintended();
		as.studyselect();
		as.preferedclick();
		as.selectprefereddestination();
		as.svebtn();
		as.completeprofile();

	}
}
