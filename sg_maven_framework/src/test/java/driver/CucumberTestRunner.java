package driver;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import common.AppIndependentMethods;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import reports.ReportUtils;

import java.util.Map;

@CucumberOptions(
        tags = "@RegressionTest",
        glue = {"stepDefinition"},
        features = {"src/test/resources/featureFiles"},
        plugin = {
                "pretty",
                "html:target/cucumberReport/cucumber-reports.html",
                "json:target/cucumberReport/cucumber.json"
        },
        dryRun = false, monochrome = true
)


public class CucumberTestRunner extends AbstractTestNGCucumberTests {
    public static WebDriver oBrowser = null;
    public static ExtentReports extent = null;
    public static ExtentTest test = null;
    public static String screenshotLocation = null;
    public static Map<String, String>  propData = null;
    public static String newUserName = null;

    @BeforeSuite
    public void loadClasses(){
        propData = AppIndependentMethods.getPropFileData("Config");
        extent = ReportUtils.startExtentReport("TestReport");
    }


    @DataProvider
    public Object[][] scenarios() {
        return super.scenarios(); // This will provide scenarios to TestNG
    }
}
