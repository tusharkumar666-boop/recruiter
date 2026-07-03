package pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllStudentspage extends BasePage {

    // Constructor
    public AllStudentspage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(xpath = "//img[contains(@class,'img-students')]")WebElement studentmenu;

    @FindBy(xpath = "//div[contains(text(),'All Students')]")WebElement allStudents;

    @FindBy(xpath = "//span[normalize-space()='Students']")WebElement firstStudent;

    // Action Methods

    public void studentstitle() {
        Actions act = new Actions(driver);
        act.moveToElement(studentmenu).perform();
    }

    public void studentdrop() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(allStudents)).click();
    }

    public void firststudent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(firstStudent)).click();
	}
}