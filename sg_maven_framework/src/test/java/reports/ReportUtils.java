package reports;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import common.AppIndependentMethods;
import driver.CucumberTestRunner;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;

public class ReportUtils extends CucumberTestRunner {
    /***************************************************
     * Method Name              : startExtentReport
     * Author                   : sg Testing
     * purpose                  : To create a extentReport html file with all the required configs
     * params                   : String reportFileName
     ****************************************************/
    public static ExtentReports startExtentReport(String reportFileName){
        String reportPath = null;
        File reportFile = null;
        File screenshot = null;
        try{
            reportPath = System.getProperty("user.dir") + "/target/extentReport";
            reportFile = new File(reportPath);
            if(!reportFile.exists()){
                reportFile.mkdirs();
            }
            screenshotLocation = reportPath+"/screenshot";
            screenshot = new File(reportPath+"/screenshot");
            if(!screenshot.exists()){
                screenshot.mkdirs();
            }

            extent = new ExtentReports(reportPath + "/" + reportFileName+".html", false);
            extent.addSystemInfo("Host Name", System.getProperty("os.name"));
            extent.addSystemInfo("User Name", System.getProperty("user.name"));
            extent.addSystemInfo("Environment", propData.get("environment"));
            extent.loadConfig(new File(System.getProperty("user.dir")+"/extent-config.xml"));
            return extent;
        }catch(Exception e){
            System.out.println("Exception in 'startExtentReport()' method. "+ e);
            return null;
        }
        finally{
            reportFile = null;
            screenshot = null;
        }
    }


    /***************************************************
     * Method Name              : endExtentReport
     * Author                   : sg Testing
     * purpose                  : To end the extent Report
     * params                   : ExtentTest test
     ****************************************************/
    public static void endExtentReport(ExtentTest test){
        try{
            extent.endTest(test);
            extent.flush();
        }catch(Exception e){
            System.out.println("Exception in 'endExtentReport()' method. "+ e);
        }
    }


    /***************************************************
     * Method Name              : writeReport
     * Author                   : sg Testing
     * purpose                  : To write the extent Report to the html file
     * params                   : WebDriver oBrowser, String status, String message
     ****************************************************/
    public static void writeReport(WebDriver oBrowser, String status, String message){
        try{
            switch(status.toLowerCase()){
                case "pass":
                    test.log(LogStatus.PASS, message);
                    break;
                case "fail":
                    test.log(LogStatus.FAIL, message + test.addScreenCapture(captureScreenshot(oBrowser)));
                    break;
                case "warning":
                    test.log(LogStatus.WARNING, message);
                    break;
                case "info":
                    test.log(LogStatus.INFO, message);
                    break;
                case "exception":
                    test.log(LogStatus.FATAL, message + test.addScreenCapture(captureScreenshot(oBrowser)));
                    break;
                case "screenshot":
                    test.log(LogStatus.PASS, message + test.addScreenCapture(captureScreenshot(oBrowser)));
                    break;
                default:
                    System.out.println("Invalid status '"+status+"' for the report.");
            }
        }catch(Exception e){
            System.out.println("Exception in 'writeReport()' method. "+ e);
        }
    }


    /***************************************************
     * Method Name              : writeReport
     * Author                   : sg Testing
     * purpose                  : To write the extent Report to the html file
     * params                   : String status, String message
     ****************************************************/
    public static void writeReport(String status, String message){
        try{
            switch(status.toLowerCase()){
                case "pass":
                    test.log(LogStatus.PASS, message);
                    break;
                case "fail":
                    test.log(LogStatus.FAIL, message);
                    break;
                case "warning":
                    test.log(LogStatus.WARNING, message);
                    break;
                case "info":
                    test.log(LogStatus.INFO, message);
                    break;
                case "exception":
                    test.log(LogStatus.FATAL, message);
                    break;
                default:
                    System.out.println("Invalid status '"+status+"' for the report.");
            }
        }catch(Exception e){
            System.out.println("Exception in 'writeReport()' method. "+ e);
        }
    }



    /***************************************************
     * Method Name              : captureScreenshot
     * Author                   : sg Testing
     * purpose                  : To capture the screenshot when required
     * params                   : WebDriver oBrowser
     ****************************************************/
    public static String captureScreenshot(WebDriver oBrowser){
        TakesScreenshot ts = null;
        File srcFile = null;
        String destination = null;
        try{
            destination = screenshotLocation+"/screenshot_"+ AppIndependentMethods.getDateTime("ddMMYYYYhhmmss")+".png";
            ts = (TakesScreenshot) oBrowser;
            srcFile = ts.getScreenshotAs(OutputType.FILE);
            FileHandler.copy(srcFile, new File(destination));
            return destination;
        }catch(Exception e){
            System.out.println("Exception in 'captureScreenshot()' method. "+ e);
            return null;
        }
    }
}
