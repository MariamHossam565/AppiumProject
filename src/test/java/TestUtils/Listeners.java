package TestUtils;

import Utils.AppiumUtils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class Listeners extends AppiumUtils implements ITestListener {

    //    ExtentReports extent ;
    ExtentTest test ;
    ExtentReports extent = ExtentReporterNG.getReporterObject();
    AppiumDriver driver ;

    @Override
    public void onTestStart(ITestResult result){

        test = extent.createTest(result.getMethod().getMethodName());

    }


    @Override
    public void onTestSuccess(ITestResult result){

        test.log(Status.PASS , "Testes Passed") ;

    }

    @Override
    public void onTestFailure(ITestResult result){

        // screenshot code
        test.fail(result.getThrowable());

        try {
            driver = (AppiumDriver) result.getTestClass().getRealClass().getField("driver")
                    .get(result.getInstance());
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        try {
            test.addScreenCaptureFromPath(getScreesnshot(result.getMethod().getMethodName(), driver),null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void onTestSkipped(ITestResult result){

    }

    public void onFinish(ITestContext result){

        extent.flush();

    }

}