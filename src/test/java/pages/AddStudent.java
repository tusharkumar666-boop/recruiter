package pages;

import java.time.Duration;
import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddStudent extends BasePage {

	// constructor
	public AddStudent(WebDriver driver) {
		super(driver);
	}

	// locators
	@FindBy(xpath = "//button[.//span[normalize-space()='Add Student']]")
	WebElement AddStudent;
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement firstnamefield;
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement lastnamefield;
	@FindBy(xpath = "//*[@id=\"side-menu\"]/div[2]/div[2]/div[3]/div[3]/div[2]/div/div/div/div")
	WebElement drpclick;
	@FindBy(xpath = "//input[@role=\"input\"]")
	WebElement searchfield;
	@FindBy(xpath = "//li[@data-option=\"Punjab\"]")
	WebElement searchresult;
	@FindBy(xpath = "(//input[@class=\"adv-phoneinput-inputnum\"])[1]")
	WebElement phonenumberfield;
	@FindBy(xpath = "//input[@class='adv-inputv2-input' and @placeholder='Email']")
	WebElement emailfield;
	@FindBy(xpath = "(//input[@class=\"adv-phoneinput-inputnum\"])[2]")
	WebElement counsellornumber;
	@FindBy(xpath = "//div[@class=\"save-ane-continue-btn\"]")
	WebElement sveandcontinue;
	@FindBy(xpath = "(//span[normalize-space()='Highest Level of Education']/following::div[@role='combobox'][1])")
	WebElement highesteduclick;
	@FindBy(xpath = "//li[@data-option='Bachelors Degree']")
	WebElement highesteducationselect;
	@FindBy(xpath = "//input[contains(@class,'completion-year')]")
	WebElement completionyear;
	@FindBy(xpath = "//span[contains(text(),'Select Grading System')]/following::div[contains(@class,'rec-single-select-selection')][1]")
	WebElement clickgradingsystem;
	@FindBy(xpath = "//span[normalize-space()=\"Please choose a grading system\"]")
	WebElement selectgradingdropdwn;
	@FindBy(xpath = "//li[contains(@data-option,'India/Scale: 0 to 10 (CGPA)')]")
	WebElement selectgradingsystem;
	@FindBy(xpath = "//span[normalize-space()='Intended Area of Study']/following::div[@role='combobox'][1]")
	WebElement clickintendedarea;
	@FindBy(xpath = "//li[@role='option' and @data-option='Computer Science & IT']")
	WebElement intendedstudyselect;
	@FindBy(xpath = "//span[normalize-space()='Intended Course Level']/following::div[@role='combobox'][2]")
	WebElement preferreddestinationclick;
	@FindBy(xpath = "//span[normalize-space()='United States of America']")
	WebElement preferreddestinationselect;
	@FindBy(xpath = "//div[@class=\"save-and-exit-btn\"]")
	WebElement sveexitbtn;
	@FindBy(xpath = "//a[normalize-space()='Complete Profile']")
	WebElement completeprofilebtn;

	// action methods
	public void studentadd() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("wiz-iframe-intent")));

			driver.findElement(By.cssSelector(".close-btn")).click();

			driver.switchTo().defaultContent();

		} catch (Exception e) {
			System.out.println("Popup not displayed");
		}

		AddStudent.click();
	}

	public void firstname(String fname) {
		 wait.sendKeys(firstnamefield, fname);
	}

	public void lastname(String lname) {
		wait.sendKeys(lastnamefield, lname);
	}

	public void clickdropdown() {
		wait.click(drpclick);
	}

	public void fieldsearch() {
		wait.click(searchfield);
	}

	public void result() {
		 wait.click(searchresult);
	}

	public void phnumberfield(String number) {
		wait.sendKeys(phonenumberfield, number);
	}

	public void fieldemail(String email) {
		wait.sendKeys(emailfield, email);
	}

	public void cousellornumber(String phnumber) {
		counsellornumber.sendKeys(phnumber);
	}

	public void svecontinuebtn() {
		 wait.click(sveandcontinue);
	}

	public void eduhigh() {
		wait.click(highesteduclick);
	}

	public void highestfield() {
		highesteduclick.click();
	}

//		public void highestdrop()
//	{
//		highesteducationdrop.click();
//	}
	public void educationselect() {
		wait.click(highesteducationselect);
	}

	public void enterCompletionDate(String date) {
		 wait.sendKeys(completionyear, date);
	}

	public void clickgrading() {
		wait.click(clickgradingsystem);
	}

	public void gradingdrop() {
		wait.click(selectgradingdropdwn);
	}

	public void gradingselect() {
		wait.click(selectgradingsystem);
	}

	public void clickintended() {
		wait.click(clickintendedarea);
	}

	public void studyselect() {
		wait.click(intendedstudyselect);
	}

	public void preferedclick() {
		 wait.click(preferreddestinationclick);
	}

	public void selectprefereddestination() {
		wait.click(preferreddestinationselect);
	}

	public void svebtn() {
		wait.click(sveexitbtn);
	}

	public void completeprofile() {
		wait.click(completeprofilebtn);
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(completeprofilebtn)).click();

	}

}
