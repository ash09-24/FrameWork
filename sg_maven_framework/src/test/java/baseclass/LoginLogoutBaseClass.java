package baseclass;

import common.AppIndependentMethods;
import driver.CucumberTestRunner;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.LoginPage;
import reports.ReportUtils;

public class LoginLogoutBaseClass extends CucumberTestRunner {





        /******************************************************************
         * Method Name          : loginToActiTime()
         * Purpose              : to login to actiTime application
         * Params               : WebDriver oBrowser, String userName, String password
         * Return Type          : boolean
         ******************************************************************/
        public static boolean loginToActiTime(WebDriver oBrowser, String userName, String password){
            try{
                AppIndependentMethods.setObject(oBrowser, LoginPage.obj_UserName_Edit, userName);
                AppIndependentMethods.setObject(oBrowser, LoginPage.obj_Password_Edit, password);
                AppIndependentMethods.clickObject(oBrowser, LoginPage.obj_Login_Button);
                Thread.sleep(2000);
                if(AppIndependentMethods.verifyElementPresent(oBrowser, HomePage.obj_SaveChanges_Button)){
                    ReportUtils.writeReport(oBrowser, "Screenshot", "Login to ActiTime was successful");
                    if(AppIndependentMethods.verifyOptionalElementPresent(oBrowser, HomePage.obj_Shortcut_Dialog)){
                        AppIndependentMethods.clickObject(oBrowser, HomePage.obj_Shortcut_Close_Button);
                    }
                    return true;
                }else{
                    ReportUtils.writeReport(oBrowser, "Fail", "Failed to login to the actiTime application");
                    return false;
                }
            }catch(Exception e){
                ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'loginToActiTime()' method. "+ e);
                return false;
            }
        }



        /******************************************************************
         * Method Name          : logoutFromActiTime()
         * Purpose              : to logout from the actiTime application
         * Params               : WebDriver oBrowser
         * Return Type          : boolean
         ******************************************************************/
        public static boolean logoutFromActiTime(WebDriver oBrowser){
            try{
                AppIndependentMethods.clickObject(oBrowser, HomePage.obj_Logout_Link);
                Thread.sleep(2000);
                if(AppIndependentMethods.verifyElementPresent(oBrowser, LoginPage.obj_LoginPageLogo_Image)){
                    ReportUtils.writeReport(oBrowser, "Screenshot", "Logout for the actiTime was successful");
                    return true;
                }else{
                    ReportUtils.writeReport(oBrowser, "Fail", "Failed to logut form the actiTime");
                    return false;
                }
            }catch(Exception e){
                ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'logoutFromActiTime()' method. "+ e);
                return false;
            }
        }
    }


