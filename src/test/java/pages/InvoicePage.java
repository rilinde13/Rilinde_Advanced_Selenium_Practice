package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InvoicePage {

    WebDriver driver;
    WebDriverWait wait;

    By invoiceHistoryPanel_id = By.id("invoice-history-panel");
    By invoicesList_id = By.id("invoices-list");

    By invoiceItems_css = By.cssSelector("[data-testid^='invoice-item-']");
    By viewInvoiceButtons_css = By.cssSelector("button[id^='view-invoice-']");
    By downloadInvoiceButtons_css = By.cssSelector("button[id^='download-invoice-']");

    By invoiceNumberText_xpath = By.xpath("//*[contains(normalize-space(),'INV-')]");
    By customerNameText_xpath = By.xpath("//*[contains(normalize-space(),'Customer:')]");
    By itemCountText_xpath = By.xpath("//*[contains(normalize-space(),'1 item')]");
    By totalAmountText_xpath = By.xpath("//*[contains(normalize-space(),'R930.60') or contains(normalize-space(),'R930')]");

    public InvoicePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void verifyInvoiceHistoryPopupIsDisplayed() {
        WebElement invoiceHistoryPanel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invoiceHistoryPanel_id)
        );

        invoiceHistoryPanel.isDisplayed();
    }

    public void verifyInvoicesListIsDisplayed() {
        WebElement invoicesList = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invoicesList_id)
        );

        invoicesList.isDisplayed();
    }

    public void verifyAtLeastOneInvoiceIsDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(invoiceItems_css));

        List<WebElement> invoiceItems = driver.findElements(invoiceItems_css);

        if (invoiceItems.size() < 1) {
            throw new AssertionError("No invoices were displayed in the invoice history popup.");
        }
    }

    public void clickViewButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(invoicesList_id));

        List<WebElement> viewButtons = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(viewInvoiceButtons_css, 0)
        );

        WebElement latestViewButton = viewButtons.get(0);

        wait.until(ExpectedConditions.elementToBeClickable(latestViewButton));

        latestViewButton.click();
    }

    public void verifyInvoiceIsDisplayed() {
        WebElement invoiceNumberText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invoiceNumberText_xpath)
        );

        invoiceNumberText.isDisplayed();
    }

    public void verifyInvoiceDetails() {
        WebElement invoiceNumberText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invoiceNumberText_xpath)
        );

        WebElement customerNameText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(customerNameText_xpath)
        );

        WebElement itemCountText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(itemCountText_xpath)
        );

        invoiceNumberText.isDisplayed();
        customerNameText.isDisplayed();
        itemCountText.isDisplayed();
    }

    public void verifyLatestInvoiceTotalAmount() {
        WebElement totalAmountText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(totalAmountText_xpath)
        );

        totalAmountText.isDisplayed();
    }

    public void verifyInvoiceHistoryDetails() {
        verifyInvoiceHistoryPopupIsDisplayed();
        verifyInvoicesListIsDisplayed();
        verifyAtLeastOneInvoiceIsDisplayed();
        verifyInvoiceDetails();
        verifyLatestInvoiceTotalAmount();
    }
}