package pages;

import base.BasePage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllStudentsPage extends BasePage {

	// Constructor
	public AllStudentsPage(WebDriver driver) {
		super(driver);
	}

	// Locators
//	@FindBy(xpath = "//img[contains(@class,'img-students')]")
//	WebElement studentmenu;
	@FindBy(xpath = "//div[contains(@class,'adv-side-nav-item__collapse-button')]")
	WebElement studentmenu;

	@FindBy(xpath = "//div[normalize-space()='All Students']")
	WebElement allStudents;

	@FindBy(xpath = "//span[normalize-space()='Students']")
	WebElement firstStudent;

	// Action Methods

	public void studentstitle() {
		 Actions act = new Actions(driver);
	        act.moveToElement(studentmenu).perform();
	}

	public void studentdrop() {
//		wait.waitForVisibility(allStudents);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.elementToBeClickable(allStudents)).click();
	
	}

	public void firststudent() {
		wait.click(firstStudent);
	}
}