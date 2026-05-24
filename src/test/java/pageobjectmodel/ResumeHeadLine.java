package pageobjectmodel;

import base.BaseClass;
import interfaceelements.ResumeHeadLineInterfaceelements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;

public class ResumeHeadLine extends BaseClass implements ResumeHeadLineInterfaceelements {

    @FindBy(xpath=resumeheadline_xpath)
    private static WebElement resumeheadline;
    @FindBy(xpath = save_xpath)
    private static WebElement save;

    public ResumeHeadLine() {
        PageFactory.initElements(driver,this);
    }
    public void keySkillsPage(){

        clickOnElement(resumeheadline);
//        passInput(      ,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty(""));

        clickOnElement(save);
    }





}

