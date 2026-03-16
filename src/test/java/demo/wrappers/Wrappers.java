package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------- BASIC ACTION WRAPPERS ----------

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void sendKeys(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
    }

    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    // ---------- GOOGLE FORM SPECIFIC WRAPPERS ----------

    public void selectByAriaLabel(By locator, String value) {
        List<WebElement> elements = driver.findElements(locator);
        for (WebElement element : elements) {
            if (value.equalsIgnoreCase(element.getAttribute("aria-label"))) {
                element.click();
                break;
            }
        }
    }

    public void selectDropdown(By dropdownLocator, String value) {

        click(dropdownLocator);

        By option = By.xpath("//div[@role='option' and @data-value='" + value + "']");

        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    // ---------- DATE & TIME UTILITIES ----------

    public String getEpochTime() {
        return String.valueOf(Instant.now().getEpochSecond());
    }

    public String getDateMinusDays(int days) {
        LocalDate date = LocalDate.now().minusDays(days);
        return date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }



    // ---------- SLEEP (ONLY WHEN REQUIRED) ----------

    public void hardWait(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000L);
    }
}
