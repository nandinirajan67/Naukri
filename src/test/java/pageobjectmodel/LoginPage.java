package pageobjectmodel;

import base.BaseClass;
import interfaceelements.LoginPageInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;


public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
@FindBy(xpath = login_xpath)
private static WebElement login;
    @FindBy(xpath = username_xpath)
    private static WebElement username;
    @FindBy(xpath = password_xpath)
    private static WebElement password;
    @FindBy (xpath = signin_xpath)
    private static WebElement signin;


    public LoginPage() {

        PageFactory.initElements(driver, this);
    }
    public static void login() throws InterruptedException {
        clickOnElement(login);
        Thread.sleep(5000);
        passInput(username,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        Thread.sleep(3000);
        clickOnElement(signin);
    }

}
