package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrap;
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    public void clickOnCalendar(WebElement webElement) {
        System.out.println("Clicking on Calendar");
        webElement.click();

    }

    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @Test
    public void testCase01() throws InterruptedException {

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        wrap.hardWait(5);

        //  Name
        wrap.sendKeys(By.xpath("(//input[@type='text'])[1]"), "Crio Learner");

        // Message with Epoch Time
        String message = "I want to be the best QA Engineer! " + wrap.getEpochTime();
        wrap.sendKeys(By.xpath("(//textarea)[1]"), message);

        // Radio button
        wrap.selectByAriaLabel(By.xpath("//div[@role='radio']"), "3 - 5");

        // Checkboxes
        wrap.selectByAriaLabel(By.xpath("//div[@role='checkbox']"), "Java");
        wrap.selectByAriaLabel(By.xpath("//div[@role='checkbox']"), "Selenium");
        wrap.selectByAriaLabel(By.xpath("//div[@role='checkbox']"), "TestNG");

        // Dropdown
        wrap.selectDropdown(By.xpath("(//div[@role='presentation'])"), "Mr");
        // Date (Today - 7)


        wrap.sendKeys(By.xpath("//input[@type='date']"), wrap.getDateMinusDays(7));

        // Time
       // wrap.sendKeys(By.xpath("//input[@type='time']"), "07:30");

        // Step 7: Enter Time

        wrap.sendKeys(By.xpath("//input[@aria-label='Hour']"), "07");

        wrap.sendKeys(By.xpath("//input[@aria-label='Minute']"), "30");

//        wrap.click(By.xpath("//div[@role='listbox']"));
//
//        wrap.click(By.xpath("//span[text()='AM']"));

        // Submit
        wrap.click(By.xpath("//span[text()='Submit']"));

        // Success message
        String successMessage = wrap.getText(
                By.xpath("//div[contains(@class,'vHW8K')]")
        );
        System.out.println("SUCCESS MESSAGE: " + successMessage);
    }


    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // ✅ Initialize wrapper AFTER driver
        wrap = new Wrappers(driver);
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}