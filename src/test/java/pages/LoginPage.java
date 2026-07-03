package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By loginButtonOnHomePage_css = By.cssSelector(".nav-user-section .user-pill");
    By emailInput_id = By.id("login-email");
    By passwordInput_id = By.id("login-password");
    By loginSubmitButton_id = By.id("login-submit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLoginButtonOnHomePage() {
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(loginButtonOnHomePage_css)
        );
        loginButton.click();
    }

    public void enterEmailAddress(String emailAddress) {
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput_id)
        );
        emailInput.clear();
        emailInput.sendKeys(emailAddress);
    }

    public void enterPassword(String password) {
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput_id)
        );
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLoginSubmitButton() {
        WebElement loginSubmitButton = wait.until(
                ExpectedConditions.elementToBeClickable(loginSubmitButton_id)
        );
        loginSubmitButton.click();
    }

    public void loginToWebsite(String emailAddress, String password) {
        clickLoginButtonOnHomePage();
        enterEmailAddress(emailAddress);
        enterPassword(password);
        clickLoginSubmitButton();
    }
}