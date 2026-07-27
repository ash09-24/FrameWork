package stepDefinition;

import common.AppIndependentMethods;
import driver.CucumberTestRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import reports.ReportUtils;

public class Hooks extends CucumberTestRunner {
    @Before
    public void Initialize(Scenario scenario){
        //Title for every scenario in extent report
        test = extent.startTest(scenario.getName());
        oBrowser = AppIndependentMethods.launchBrowser(propData.get("browserName"));
        Assert.assertNotNull(oBrowser, "oBrowser is still null in Hooks @Before method");
    }

    @After
    public void tearDown(Scenario scenario){
        String scenarioName = null;
        TakesScreenshot ts = null;
        try{
            scenarioName = scenario.getName().replace(" ", "_");
            if(scenario.isFailed()){
                ts = (TakesScreenshot) oBrowser;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenarioName);
            }
            ReportUtils.endExtentReport(test);
            if(oBrowser!=null){
                oBrowser.close();
                oBrowser = null;
            }
        }catch(Exception e){
            System.out.println("Exception in 'tearDown()' method. " + e);
        }
    }
}
