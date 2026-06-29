package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage extends BasePage{
	
	
	//constructor
	public Loginpage(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//input[@name='email']") WebElement emailfield;
	@FindBy(xpath="//input[@id='password-input']")WebElement pwdfield;
	@FindBy(xpath="//button[@type=\"submit\"]")WebElement loginbtn;
	@FindBy(xpath="//a[normalize-space()='Next']") WebElement nextbtn;
	@FindBy(xpath="//*[@id=\"wzrk-cancel\"]") WebElement skipbtn;
	@FindBy(xpath="//*[contains(@class,'rec-dashboard-header-title')]") WebElement verifyheading;
	@FindBy(xpath="//*[contains(text(),'These credentials do not match our records.')]")WebElement errorMessage;
	
	//action methods
	public void fieldemail(String email)
	{
		emailfield.sendKeys(email);
	}
	public void fieldpwd(String pwd)
	{
		pwdfield.sendKeys(pwd);
	}
	public void btn()
	{
		loginbtn.click();
	}
	public void btnnext()
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	        By.xpath("//iframe[contains(@id,'wiz-iframe-intent')]")
	    ));

	    wait.until(ExpectedConditions.elementToBeClickable(nextbtn)).click();

	    driver.switchTo().defaultContent();
	}
	
	
	
	public void btnskip()
	{
		try 
		{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	        By.xpath("//iframe[contains(@id,'wiz-iframe-intent')]")
	 ));

	    wait.until(ExpectedConditions.elementToBeClickable(By.id("wzrk-cancel"))).click();
	    driver.switchTo().defaultContent();
	    System.out.println("Skip clicked");
		}catch(Exception e) {
		driver.switchTo().defaultContent();
        System.out.println("Skip not found, continuing");
    }
	}
	
	
	
	
	
	public String getheading()
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    return wait.until(ExpectedConditions.visibilityOf(verifyheading)).getText();
	}
	
	
	public String getErrorMessage()
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText().trim();
	}
	
	
//	public  String getheading()
//	
//	{
//		try {
//			System.out.println(verifyheading.getText());
//		return(verifyheading.getText());
//		}
//		catch(Exception e)
//		{
//			return (e.getMessage());
//		}
	}
	


