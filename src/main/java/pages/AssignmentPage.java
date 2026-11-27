package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By assignmentLink = By.xpath("//p[normalize-space()='Assignments']");

    public AssignmentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.documentElement.scrollHeight);");
    }

    public void clickAssignment() {
        wait.until(ExpectedConditions.elementToBeClickable(assignmentLink)).click();
    }
}