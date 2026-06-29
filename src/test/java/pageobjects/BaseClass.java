package pageobjects;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

public class BaseClass {

    public static WebDriver driver;
    public Properties p;

    @BeforeMethod
    public void setup() throws IOException {

        FileReader reader = new FileReader("./src/test/resources/config.properties");
        p = new Properties();
        p.load(reader);

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    
        driver.get(p.getProperty("appURL"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
    
    public static String captureScreen(String testName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

        File dest = new File(path);
        FileUtils.copyFile(src, dest);

        return path;
    }
    
}