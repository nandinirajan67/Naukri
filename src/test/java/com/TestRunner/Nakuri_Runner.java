package com.TestRunner;

import base.BaseClass;
import listener.ExtentReport_Test;
import listener.ITestListenerClass;
import org.testng.annotations.*;
import pageobjectmanager.PageObjectManager;

import java.io.IOException;

public class Nakuri_Runner {

    @Listeners(ITestListenerClass.class)
    public class NakuriRunner extends BaseClass {

        @BeforeClass
        public static void setupProperty(){
            launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
            launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));

        }

        @Test
        public void nakuriLogin() throws InterruptedException {
            ExtentReport_Test.extentTest = extentReports.createTest("Login Test"+":" + Thread.currentThread().
                    getStackTrace()[1].getMethodName().toString()).info("Nakuri Web Application Testing");
            Thread.sleep(3000);

            PageObjectManager.getPageObjectManager().getLoginpage().login();

        }
        @Test
        public  void profileUpdate(){
            PageObjectManager.getPageObjectManager().getProfileUpdatePage();
        }

        @Test
        public void resumeUpload(){
            PageObjectManager.getPageObjectManager().getResumeUpload();
        }
        @BeforeSuite
        public void reportStart(){
            extentReportStart(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("start"));
        }

        @AfterSuite
        public void reportEnd() throws IOException {
            extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("end"));
        }
    }

}
