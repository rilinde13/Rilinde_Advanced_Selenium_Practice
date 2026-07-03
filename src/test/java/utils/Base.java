package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import pages.InvoicePage;
import pages.LandingPage;
import pages.LearningMaterialsPage;
import pages.LoginPage;
import pages.WebAutomationAdvancePage;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();

    public WebDriver driver = browserFactory.startBrowser(
            "chrome",
            "https://ndosisimplifiedautomation.vercel.app/"
    );

    public LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
    public LandingPage landingPage = PageFactory.initElements(driver, LandingPage.class);
    public LearningMaterialsPage learningMaterialsPage = PageFactory.initElements(driver, LearningMaterialsPage.class);
    public WebAutomationAdvancePage webAutomationAdvancePage = PageFactory.initElements(driver, WebAutomationAdvancePage.class);
    public InvoicePage invoicePage = PageFactory.initElements(driver, InvoicePage.class);
}