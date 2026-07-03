package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebAutomationAdvancePage {

    WebDriver driver;
    WebDriverWait wait;

    By inventoryFormHeading_xpath = By.xpath("//h3[contains(normalize-space(),'Inventory Form')]");

    By deviceTypeDropdown_id = By.id("deviceType");
    By brandDropdown_id = By.id("brand");
    By storage128GBRadioButton_id = By.id("storage-128GB");
    By colorDropdown_id = By.id("color");
    By quantityInput_id = By.id("quantity");
    By deliveryAddressInput_id = By.id("address");
    By nextButton_id = By.id("inventory-next-btn");

    By reviewSection_css = By.cssSelector("[data-testid='inventory-review-step']");
    By extrasSection_css = By.cssSelector("[data-testid='extras-section']");

    By shippingStandardOption_id = By.id("shipping-option-standard");
    By shippingExpressOption_id = By.id("shipping-option-express");

    By warrantyNoneOption_id = By.id("warranty-option-none");
    By warrantyOneYearOption_id = By.id("warranty-option-1yr");
    By warrantyTwoYearOption_id = By.id("warranty-option-2yr");

    By discountCodeInput_id = By.id("discount-code");
    By applyDiscountButton_id = By.id("apply-discount-btn");

    By pricingSummary_css = By.cssSelector("[data-testid='pricing-summary']");
    By backButton_id = By.id("inventory-back-btn");
    By addToCartButton_id = By.id("add-to-cart-btn");

    By confirmPurchaseButton_id = By.id("purchase-device-btn");

    By orderSuccessfulToast_id = By.id("purchase-success-toast");
    By viewInvoiceButton_id = By.id("view-history-btn");

    public WebAutomationAdvancePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void verifyUserIsOnWebAutomationAdvancePage() {
        WebElement inventoryFormHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(inventoryFormHeading_xpath)
        );

        inventoryFormHeading.isDisplayed();
    }

    public void selectDeviceTypePhone() {
        WebElement deviceTypeDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(deviceTypeDropdown_id)
        );

        Select selectDeviceType = new Select(deviceTypeDropdown);
        selectDeviceType.selectByVisibleText("Phone");
    }

    public void selectBrandApple() {
        WebElement brandDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(brandDropdown_id)
        );

        Select selectBrand = new Select(brandDropdown);
        selectBrand.selectByVisibleText("Apple");
    }

    public void selectStorage128GB() {
        WebElement storage128GBRadioButton = wait.until(
                ExpectedConditions.elementToBeClickable(storage128GBRadioButton_id)
        );

        storage128GBRadioButton.click();
    }

    public void selectColorBlue() {
        WebElement colorDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(colorDropdown_id)
        );

        Select selectColor = new Select(colorDropdown);
        selectColor.selectByVisibleText("Blue");
    }

    public void enterQuantity(String quantity) {
        WebElement quantityInput = wait.until(
                ExpectedConditions.elementToBeClickable(quantityInput_id)
        );

        quantityInput.clear();
        quantityInput.sendKeys(quantity);
    }

    public void enterDeliveryAddress(String deliveryAddress) {
        WebElement deliveryAddressInput = wait.until(
                ExpectedConditions.elementToBeClickable(deliveryAddressInput_id)
        );

        deliveryAddressInput.clear();
        deliveryAddressInput.sendKeys(deliveryAddress);
    }

    public void clickNextButton() {
        WebElement nextButton = wait.until(
                ExpectedConditions.elementToBeClickable(nextButton_id)
        );

        nextButton.click();
    }

    public void verifyReviewStepIsDisplayed() {
        WebElement reviewSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(reviewSection_css)
        );

        reviewSection.isDisplayed();
    }

    public void verifyExtrasSectionIsDisplayed() {
        WebElement extrasSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(extrasSection_css)
        );

        extrasSection.isDisplayed();
    }

    public void selectStandardShipping() {
        WebElement standardShippingOption = wait.until(
                ExpectedConditions.elementToBeClickable(shippingStandardOption_id)
        );

        standardShippingOption.click();
    }

    public void selectExpressShipping() {
        WebElement expressShippingOption = wait.until(
                ExpectedConditions.elementToBeClickable(shippingExpressOption_id)
        );

        expressShippingOption.click();
    }

    public void selectNoWarranty() {
        WebElement warrantyNoneOption = wait.until(
                ExpectedConditions.elementToBeClickable(warrantyNoneOption_id)
        );

        warrantyNoneOption.click();
    }

    public void selectOneYearWarranty() {
        WebElement warrantyOneYearOption = wait.until(
                ExpectedConditions.elementToBeClickable(warrantyOneYearOption_id)
        );

        warrantyOneYearOption.click();
    }

    public void selectTwoYearWarranty() {
        WebElement warrantyTwoYearOption = wait.until(
                ExpectedConditions.elementToBeClickable(warrantyTwoYearOption_id)
        );

        warrantyTwoYearOption.click();
    }

    public void enterDiscountCode(String discountCode) {
        WebElement discountCodeInput = wait.until(
                ExpectedConditions.elementToBeClickable(discountCodeInput_id)
        );

        discountCodeInput.clear();
        discountCodeInput.sendKeys(discountCode);
    }

    public void clickApplyDiscountButton() {
        WebElement applyDiscountButton = wait.until(
                ExpectedConditions.elementToBeClickable(applyDiscountButton_id)
        );

        applyDiscountButton.click();
    }

    public void verifyPricingSummaryIsDisplayed() {
        WebElement pricingSummary = wait.until(
                ExpectedConditions.visibilityOfElementLocated(pricingSummary_css)
        );

        pricingSummary.isDisplayed();
    }

    public void clickBackButton() {
        WebElement backButton = wait.until(
                ExpectedConditions.elementToBeClickable(backButton_id)
        );

        backButton.click();
    }

    public void clickAddToCartButton() {
        WebElement addToCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton_id)
        );

        addToCartButton.click();
    }

    public void clickConfirmPurchaseButton() {
        WebElement confirmPurchaseButton = wait.until(
                ExpectedConditions.elementToBeClickable(confirmPurchaseButton_id)
        );

        confirmPurchaseButton.click();
    }

    public void verifyOrderWasSuccessful() {
        WebElement orderSuccessfulToast = wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderSuccessfulToast_id)
        );

        orderSuccessfulToast.isDisplayed();
    }

    public void clickViewInvoiceButton() {
        WebElement viewInvoiceButton = wait.until(
                ExpectedConditions.elementToBeClickable(viewInvoiceButton_id)
        );

        viewInvoiceButton.click();
    }

    public void completeFirstPartOfInventoryForm(String quantity, String deliveryAddress) {
        selectDeviceTypePhone();
        selectBrandApple();
        selectStorage128GB();
        selectColorBlue();
        enterQuantity(quantity);
        enterDeliveryAddress(deliveryAddress);
        clickNextButton();
    }

    public void completeSecondPartOfInventoryForm(String discountCode) {
        verifyReviewStepIsDisplayed();
        verifyExtrasSectionIsDisplayed();
        selectExpressShipping();
        selectOneYearWarranty();
        enterDiscountCode(discountCode);
        clickApplyDiscountButton();
        verifyPricingSummaryIsDisplayed();
        clickConfirmPurchaseButton();
    }
}