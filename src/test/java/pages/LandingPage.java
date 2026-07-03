package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage {

    WebDriver driver;
    WebDriverWait wait;

    By welcomeBackRilindeHeading_xpath = By.xpath("//h2[.//span[normalize-space()='Welcome'] and .//span[normalize-space()='back,'] and .//span[normalize-space()='Rilinde']]");
    By learnDropdownButton_xpath = By.xpath("//button[contains(@class,'nav-dropdown-trigger')][.//span[normalize-space()='Learn']]");
    By learningMaterialsOption_xpath = By.xpath("//button[contains(@class,'nav-dropdown-item')][.//span[normalize-space()='Learning Materials']]");

    public LandingPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void verifyUserIsLoggedIn() {
        WebElement welcomeBackRilindeHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(welcomeBackRilindeHeading_xpath)
        );
        welcomeBackRilindeHeading.isDisplayed();
    }

    public void clickLearnDropdownButton() {
        WebElement learnDropdownButton = wait.until(
                ExpectedConditions.elementToBeClickable(learnDropdownButton_xpath)
        );
        learnDropdownButton.click();
    }

    public void clickLearningMaterialsOption() {
        WebElement learningMaterialsOption = wait.until(
                ExpectedConditions.elementToBeClickable(learningMaterialsOption_xpath)
        );
        learningMaterialsOption.click();
    }

    public void navigateToLearningMaterials() {
        clickLearnDropdownButton();
        clickLearningMaterialsOption();
    }
}