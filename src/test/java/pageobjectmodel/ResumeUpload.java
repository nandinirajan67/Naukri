package pageobjectmodel;

import base.BaseClass;
import interfaceelements.ResumeUploadPageInterfaceElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResumeUpload extends BaseClass implements ResumeUploadPageInterfaceElements {

    @FindBy(xpath=resumeupload_xpath)
    private static WebElement resumeupload;

    public ResumeUpload() {
        PageFactory.initElements(driver,this);
    }
    public static void resumeUpload(){

        clickOnElement(resumeupload);

    }
}
