package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import utils.Base;

public class InventoryFormTests extends Base {

    @Test
    public void userShouldBeAbleToCompleteInventoryPurchase() throws InterruptedException {

        loginPage.loginToWebsite("rilinde41@gmail.com", "Test@1234");

        Thread.sleep(3000);

        landingPage.verifyUserIsLoggedIn();

        landingPage.clickLearnDropdownButton();
        landingPage.clickLearningMaterialsOption();

        Thread.sleep(3000);

        learningMaterialsPage.verifyUserIsOnLearningMaterialsPage();
        learningMaterialsPage.clickWebAutomationAdvanceTab();

        Thread.sleep(3000);

        webAutomationAdvancePage.verifyUserIsOnWebAutomationAdvancePage();

        webAutomationAdvancePage.completeFirstPartOfInventoryForm(
                "2",
                "123 Test Street"
        );

        Thread.sleep(2000);

        webAutomationAdvancePage.completeSecondPartOfInventoryForm("SAVE10");

        Thread.sleep(2000);

        webAutomationAdvancePage.verifyOrderWasSuccessful();
        webAutomationAdvancePage.clickViewInvoiceButton();

        Thread.sleep(2000);

        invoicePage.verifyInvoiceHistoryPopupIsDisplayed();
        invoicePage.clickViewButton();

        Thread.sleep(2000);

        invoicePage.verifyInvoiceIsDisplayed();
        invoicePage.verifyInvoiceDetails();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
