package common;

import driver.CucumberTestRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import reports.ReportUtils;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.*;

public class AppIndependentMethods extends CucumberTestRunner {
    /***************************************************
     * Method Name              : getDateTime
     * Author                   : sg Testing
     * purpose                  : To generate timestamp
     * params                   : String format
     ****************************************************/
    public static String getDateTime(String format){
        Date dt = null;
        SimpleDateFormat sdf = null;
        try{
            dt = new Date();
            sdf = new SimpleDateFormat(format);
            return sdf.format(dt);
        }catch(Exception e){
            ReportUtils.writeReport("Exception", "Exception in 'getDateTime()' method. "+ e);
            return null;
        }finally{
            dt = null;
            sdf = null;
        }
    }



    /******************************************************************
     * Method Name          : launchBrowser()
     * Purpose              : to launch the required browsers viz., chrome/firefox/edge
     * Author               : sg Tester
     * Params               : String browserName
     * return Type          : WebDriver
     * Created Date         :
     * Modified Date        :
     * Reviewed By          :
     ******************************************************************/
    public static WebDriver launchBrowser(String browserName) {
        WebDriver oDriver = null;
        try{
            switch(browserName.toLowerCase()){
                case "chrome":
                    oDriver = new ChromeDriver();
                    break;
                case "firefox":
                    oDriver = new FirefoxDriver();
                    break;
                case "edge":
                    oDriver = new EdgeDriver();
                    break;
                default:
                    ReportUtils.writeReport("Fail", "Invalid browser Name '"+browserName+"' was provided. The supported browsers are chrome/Firefox/Edge only");
            }

            if(oDriver!=null){
                oDriver.manage().window().maximize();
                ReportUtils.writeReport(oDriver, "Pass", "The '"+browserName+"' browser was launched successful");
                return oDriver;
            }else{
                ReportUtils.writeReport("Fail", "Failed to open the '"+browserName+"' browser");
                return null;
            }
        }catch(Exception e){
            ReportUtils.writeReport("Exception", "Exception in 'launchBrowser()' method. "+ e);
            return null;
        }
    }


    /******************************************************************
     * Method Name          : clickObject()
     * Purpose              : to perform click operation on the elements
     * Params               : WebDriver oBrowser, By objBy
     * Return Type          : boolean
     ******************************************************************/
    public static boolean clickObject(WebDriver oBrowser, By objBy){
        WebElement oEle = null;
        try{
            oEle = oBrowser.findElement(objBy);
            if(oEle.isDisplayed()){
                oEle.click();
                ReportUtils.writeReport(oBrowser, "Pass", "The element '"+objBy+"' was clicked successful");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail", "Failed to find the element '"+objBy+"' in the DOM");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'clickObject()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : setObject()
     * Purpose              : to perform sendKeys() operation on the elements
     * Params               : WebDriver oBrowser, By objBy, String strData
     * Return Type          : boolean
     ******************************************************************/
    public static boolean setObject(WebDriver oBrowser, By objBy, String strData){
        WebElement oEle = null;
        try{
            oEle = oBrowser.findElement(objBy);
            if(oEle.isDisplayed()){
                oEle.sendKeys(strData);
                ReportUtils.writeReport(oBrowser, "Pass","The data '"+strData+"' was set in the element '"+objBy+"' successful");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail","Failed to find the element '"+objBy+"' in the DOM");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'setObject()' method. " + e);
            return false;
        }
    }



    /******************************************************************
     * Method Name          : clearAndSetObject()
     * Purpose              : to perform sendKeys() operation on the elements after clearing the exisitng values
     * Params               : WebDriver oBrowser, By objBy, String strData
     * Return Type          : boolean
     ******************************************************************/
    public static boolean clearAndSetObject(WebDriver oBrowser, By objBy, String strData){
        WebElement oEle = null;
        try{
            oEle = oBrowser.findElement(objBy);
            if(oEle.isDisplayed()){
                oEle.clear();
                oEle.sendKeys(strData);
                ReportUtils.writeReport(oBrowser, "Pass","The data '"+strData+"' was set in the element '"+objBy+"' successful");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail","Failed to find the element '"+objBy+"' in the DOM");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'clearAndSetObject()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : compareExactValues()
     * Purpose              : to perform exact comparision between actual & expected values
     * Params               : WebDriver oBrowser, By objBy, String strData
     * Return Type          : boolean
     ******************************************************************/
    public static boolean compareExactValues(WebDriver oBrowser, String actualValue, String expectedValue) {
        try{
            if(actualValue.equals(expectedValue)){
                ReportUtils.writeReport(oBrowser, "Pass", "Both actual '"+actualValue+"' & expected '"+expectedValue+"' values are matching");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail", "Mis-match in both actual '"+actualValue+"' & expected '"+expectedValue+"' values");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'compareExactValues()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : comparePartialValues()
     * Purpose              : to perform partial comparision between actual & expected values
     * Params               : WebDriver oBrowser, By objBy, String strData
     * Return Type          : boolean
     ******************************************************************/
    public static boolean comparePartialValues(WebDriver oBrowser, String actualValue, String expectedValue) {
        try{
            if(actualValue.contains(expectedValue)){
                ReportUtils.writeReport(oBrowser, "Pass", "Both actual '"+actualValue+"' & expected '"+expectedValue+"' values are matching");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail", "Mis-match in both actual '"+actualValue+"' & expected '"+expectedValue+"' values");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'comparePartialValues()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : verifyElementPresent()
     * Purpose              : to validate the presence of element in the DOM
     * Params               : WebDriver oBrowser, By objBy
     * Return Type          : boolean
     ******************************************************************/
    public static boolean verifyElementPresent(WebDriver oBrowser, By objBy) {
        List<WebElement> oEles = null;
        try{
            oEles = oBrowser.findElements(objBy);
            if(oEles.size() > 0){
                ReportUtils.writeReport(oBrowser, "Pass", "The element '"+objBy+"' exist in the DOM");
                return true;
            }else{
                ReportUtils.writeReport(oBrowser, "Fail", "Failed to locate the element '"+objBy+"' in the DOM");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'verifyElementPresent()' method. " + e);
            return false;
        }
    }



    /******************************************************************
     * Method Name          : verifyElementNotPresent()
     * Purpose              : to validate non-presence of element in the DOM
     * Params               : WebDriver oBrowser, By objBy
     * Return Type          : boolean
     ******************************************************************/
    public static boolean verifyElementNotPresent(WebDriver oBrowser, By objBy) {
        List<WebElement> oEles = null;
        try{
            oEles = oBrowser.findElements(objBy);
            if(oEles.size() > 0){
                ReportUtils.writeReport(oBrowser, "Fail", "The element '"+objBy+"' still exist in the DOM");
                return false;
            }else{
                ReportUtils.writeReport(oBrowser, "Pass", "The element '"+objBy+"' doesnot exist in the DOM");
                return true;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'verifyElementNotPresent()' method. " + e);
            return false;
        }
    }



    /******************************************************************
     * Method Name          : verifyOptionalElementPresent()
     * Purpose              : to validate presence ofoptional element in the DOM
     * Params               : WebDriver oBrowser, By objBy
     * Return Type          : boolean
     ******************************************************************/
    public static boolean verifyOptionalElementPresent(WebDriver oBrowser, By objBy) {
        List<WebElement> oEles = null;
        try{
            oEles = oBrowser.findElements(objBy);
            if(oEles.size() > 0){
                return true;
            }else{
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'verifyOptionalElementPresent()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : verifyText()
     * Purpose              : to validate text from the element
     * Params               : WebDriver oBrowser, By objBy, String objectType, String expectedValue
     * Return Type          : boolean
     ******************************************************************/
    public static boolean verifyText(WebDriver oBrowser, By objBy, String objectType, String expectedValue){
        WebElement oEle = null;
        Select oSelect = null;
        String actual = null;
        try{
            oEle = oBrowser.findElement(objBy);
            if(oEle.isDisplayed()){
                switch(objectType.toLowerCase()){
                    case "text":
                        actual = oEle.getText();
                        break;
                    case "value":
                        actual = oEle.getAttribute("value");
                        break;
                    case "dropdown":
                        oSelect = new Select(oEle);
                        actual = oSelect.getFirstSelectedOption().getText();
                        break;
                    default:
                        ReportUtils.writeReport(oBrowser, "Fail", "Invalid object type '"+objectType+"' was specified. The supported ones are text/value/dropdown");
                        return false;
                }

                return compareExactValues(oBrowser, actual, expectedValue);
            }else{
                ReportUtils.writeReport(oBrowser, "Fail", "Failed to find the element '"+objBy+"' in the DOM");
                return false;
            }
        }catch(Exception e){
            ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'verifyText()' method. " + e);
            return false;
        }
    }


    /******************************************************************
     * Method Name          : getPropFileData()
     * Purpose              : to read the PropFile data as Map<String, String>
     * Params               : String propFileName
     * Return Type          : Map<String, String>
     ******************************************************************/
    public static Map<String, String> getPropFileData(String propFileName){
        FileInputStream fin = null;
        Properties prop = null;
        Map<String, String> objData = null;
        try{
            fin = new FileInputStream(System.getProperty("user.dir") +"\\src\\main\\resources\\"+propFileName+".properties");
            prop = new Properties();
            prop.load(fin);
            objData = new HashMap<String, String>();

            Set<Map.Entry<Object, Object>> both = prop.entrySet();
            Iterator<Map.Entry<Object, Object>> it = both.iterator();
            while(it.hasNext()){
                Map.Entry<Object, Object> mp = it.next();
                objData.put(mp.getKey().toString(), mp.getValue().toString());
            }
            return objData;
        }catch(Exception e){
            ReportUtils.writeReport("Exception", "Exception in 'getPropFileData()' method. " + e);
            return null;
        }
        finally
        {
            try{
                fin.close();
                fin = null;
                prop = null;
            }catch(Exception e){
            }
        }
    }
}
