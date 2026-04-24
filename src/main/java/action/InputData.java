package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InputData {

    public static void input(WebDriver driver, String inputEmail, String inputFirstname, String inputLastname, String inputCompany, String inputPhoneNumber, String inputComments) {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement email = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement firstName = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("FirstName")));
        WebElement lastName = driver.findElement(By.id("LastName"));
        WebElement company = driver.findElement(By.id("Company"));
        WebElement phoneNumber = driver.findElement(By.id("Phone"));
        WebElement comments = driver.findElement(By.id("Comments"));

        email.sendKeys(inputEmail);
        firstName.sendKeys(inputFirstname);
        lastName.sendKeys(inputLastname);
        company.sendKeys(inputCompany);
        phoneNumber.sendKeys(inputPhoneNumber);
        comments.sendKeys(inputComments);
    }

    public static void click(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
    }

    public static void selectDropdown(WebDriver driver, By locator, String visibleText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }
}
