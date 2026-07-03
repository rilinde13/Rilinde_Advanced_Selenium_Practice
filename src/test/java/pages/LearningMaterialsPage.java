package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LearningMaterialsPage {

    WebDriver driver;

    By readyToPracticeHeading_xpath = By.xpath("//*[contains(text(),'Ready to practice')]");
    By webAutomationAdvanceTab_xpath = By.xpath("//*[contains(text(),'Web Automation Advance')]");

    public LearningMaterialsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyUserIsOnLearningMaterialsPage() {
        driver.findElement(readyToPracticeHeading_xpath).isDisplayed();
    }

    public void clickWebAutomationAdvanceTab() {
        driver.findElement(webAutomationAdvanceTab_xpath).click();
    }
}