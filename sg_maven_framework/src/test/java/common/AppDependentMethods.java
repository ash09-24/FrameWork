package common;

import driver.CucumberTestRunner;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import reports.ReportUtils;

public class AppDependentMethods extends CucumberTestRunner {
    /******************************************************************
     * Method Name          : navigateURL()
     * Purpose              : to launch the required browsers viz., chrome/firefox/edge
     * Params               : WebDriver oBrowser, String strURL
     * Return Type          : boolean
     ******************************************************************/
    public static boolean navigateURL(WebDriver oBrowser, String strURL){
        try{
            oBrowser.navigate().to(strURL);
            Thread.sleep(2000);
            return AppIndependentMethods.verifyText(oBrowser, LoginPage.obj_LoginPage_Header, "Text", "Please identify yourself");
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'navigateURL()' method. "+ e);
            return false;
        }
    }
}
