package listener;

import base.BaseClass;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.IOException;

    public class ITestListenerClass extends BaseClass implements ITestListener {
        @Override
        public void onTestStart(ITestResult result){

        }

        @Override
        public void onTestSuccess(ITestResult result) {
            try{
                ExtentReport_Test.extentTest.pass(result.getMethod().getMethodName()+" : "+ "Test Pass",
                        MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onTestFailure(ITestResult result) {
            try {
                ExtentReport_Test.extentTest.fail(result.getMethod().getMethodName() + ":" + "Test Fail",
                        MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());

            } catch (Exception e) {
                e.printStackTrace();
            }
        }}
