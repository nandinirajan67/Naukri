package pageobjectmodel;

import base.BaseClass;
import interfaceelements.ProfileUpdatePageInterfaceeEements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfileUpdatePage extends BaseClass implements ProfileUpdatePageInterfaceeEements {

    @FindBy(xpath= profileEdit_xpath)
    private static WebElement profile;

    public ProfileUpdatePage() {
        PageFactory.initElements(driver,this);
    }
    public void profileUpdate(){
        clickOnElement(profile);
    }


}
