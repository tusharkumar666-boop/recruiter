package pageobjects;

import java.time.Duration;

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
		firstnamefield.sendKeys(fname);
	}

	public void lastname(String lname) {
		lastnamefield.sendKeys(lname);
	}

	public void clickdropdown() {
		drpclick.click();
	}

	public void fieldsearch() {
		searchfield.click();
	}

	public void result() {
		searchresult.click();
	}

	public void phnumberfield(String number) {
		phonenumberfield.sendKeys(number);
	}

	public void fieldemail(String email) {
		emailfield.sendKeys(email);
	}

	public void cousellornumber(String phnumber) {
		counsellornumber.sendKeys(phnumber);
	}


	public void svecontinuebtn() {
		sveandcontinue.click();
	}

	public void eduhigh() {
		wait.waitforClickable(highesteduclick);
		highesteduclick.click();
	}

	public void highestfield() {
		highesteduclick.click();
	}

//		public void highestdrop()
//	{
//		highesteducationdrop.click();
//	}
	public void educationselect() {
		wait.waitForVisibility(highesteducationselect);
	    highesteducationselect.click();
//		highesteducationselect.click();
	}

	public void enterCompletionDate(String date) {
		completionyear.sendKeys(date);
	}

	public void clickgrading() {
		clickgradingsystem.click();
	}

	public void gradingdrop() {
		selectgradingdropdwn.click();
	}

	public void gradingselect() {
		selectgradingsystem.click();
	}

	public void clickintended() {
		clickintendedarea.click();
	}

	public void studyselect() {
		intendedstudyselect.click();
	}

	public void preferedclick() {
		preferreddestinationclick.click();
	}

	public void selectprefereddestination() {
		preferreddestinationselect.click();
	}

	public void svebtn() {
		sveexitbtn.click();
	}

	public void completeprofile() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(completeprofilebtn)).click();

	}

}
