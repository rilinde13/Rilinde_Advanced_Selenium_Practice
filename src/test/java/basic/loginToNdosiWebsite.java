package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class loginToNdosiWebsite {

    WebDriver driver;

    @BeforeTest
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
    }

    @Test
    public void clickLoginTest() {
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button")).click();
    }

    @Test(dependsOnMethods = "clickLoginTest")
    public void enterEmailTest() {
        driver.findElement(By.id("login-email")).sendKeys("rilinde41@gmail.com");
    }

    @Test(dependsOnMethods = "enterEmailTest")
    public void enterPasswordTest() {
        driver.findElement(By.id("login-password")).sendKeys("Test@1234");
    }

    @Test(dependsOnMethods = "enterPasswordTest")
    public void clickSubmitButtonTest() throws InterruptedException {
        driver.findElement(By.id("login-submit")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickSubmitButtonTest")
    public void clickLearnMenuTest() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickLearnMenuTest")
    public void clickLearningMaterialTest() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickLearningMaterialTest")
    public void clickWebAutomationBasicFormTabTest() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"tab-btn-password\"]/span[2]")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickWebAutomationBasicFormTabTest")
    public void expandBasicFormRequirementsTest() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"basic-form-requirements\"]/summary")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "expandBasicFormRequirementsTest")
    public void enterFullNameTest() {
        driver.findElement(By.name("name")).sendKeys("John Doe");
    }

    @Test(dependsOnMethods = "enterFullNameTest")
    public void enterEmailAddressTest() {
        driver.findElement(By.id("email")).sendKeys("john@test.com");
    }

    @Test(dependsOnMethods = "enterEmailAddressTest")
    public void enterAgeTest() {
        driver.findElement(By.id("age")).sendKeys("25");
    }

    @Test(dependsOnMethods = "enterAgeTest")
    public void selectGenderTest() {
        driver.findElement(By.name("gender")).sendKeys("Male");
    }

    @Test(dependsOnMethods = "selectGenderTest")
    public void selectCountryTest() {
        driver.findElement(By.name("country")).sendKeys("South Africa");
    }

    @Test(dependsOnMethods = "selectCountryTest")
    public void selectExperienceLevelTest() {
        driver.findElement(By.name("experience")).sendKeys("Intermediate (2-5 years)");
    }

    @Test(dependsOnMethods = "selectExperienceLevelTest")
    public void selectSkillsTest() {
        driver.findElement(By.id("skill-javascript")).click();
        driver.findElement(By.id("skill-selenium")).click();
    }

    @Test(dependsOnMethods = "selectSkillsTest")
    public void enterCommentsTest() {
        driver.findElement(By.name("comments")).sendKeys("test automation practice");
    }

    @Test(dependsOnMethods = "enterCommentsTest")
    public void subscribeToNewsletterTest() {
        driver.findElement(By.name("newsletter")).click();
    }

    @Test(dependsOnMethods = "subscribeToNewsletterTest")
    public void acceptTermsAndConditionsTest() {
        driver.findElement(By.id("terms")).click();
    }

    @Test(dependsOnMethods = "acceptTermsAndConditionsTest")
    public void clickValidateTest() throws InterruptedException {
        driver.findElement(By.id("validate-btn")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickValidateTest")
    public void clickSubmitFormTest() throws InterruptedException {
        driver.findElement(By.id("submit-btn")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickSubmitFormTest")
    public void clickSubmissionsButtonTest() throws InterruptedException {
        driver.findElement(By.id("submissions-toggle-btn")).click();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickSubmissionsButtonTest")
    public void viewSubmissionTest() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"practice-form\"]/details/summary")).click();
        Thread.sleep(2000);
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }

}