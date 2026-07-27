package baseclass;

import common.AppIndependentMethods;
import driver.CucumberTestRunner;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.UsersPage;
import reports.ReportUtils;

import java.util.List;
import java.util.Map;

public class UserFunctionalityBaseClass extends CucumberTestRunner {
        /******************************************************************
         * Method Name          : createUser()
         * Purpose              : to create the new user in actiTime
         * Params               : WebDriver oBrowser, Map<String, String> objData
         * Return Type          : String
         ******************************************************************/
        public static String createUser(WebDriver oBrowser, DataTable dataTable){
            String userName = null;
            List<Map<String, String>> inputData = null;
            try{
                inputData = dataTable.asMaps(String.class, String.class);
                AppIndependentMethods.clickObject(oBrowser, UsersPage.obj_USERS_Menu);
                Thread.sleep(2000);
                AppIndependentMethods.clickObject(oBrowser, UsersPage.obj_AddUser_Button);
                Thread.sleep(2000);
                AppIndependentMethods.verifyText(oBrowser, UsersPage.obj_AddUser_Label, "Text", "Add User");
                ReportUtils.writeReport(oBrowser, "Screenshot", "'Add User' page opened susccessful");
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_FirstName_Edit, inputData.get(0).get("user_FirstName"));
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_LastName_Edit, inputData.get(0).get("user_LastName"));
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_Email_Edit, inputData.get(0).get("user_email"));
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_UserName_Edit, inputData.get(0).get("user_UserName"));
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_Password_Edit, inputData.get(0).get("user_password"));
                AppIndependentMethods.setObject(oBrowser, UsersPage.obj_User_RetypePassword_Edit, inputData.get(0).get("user_RetypePassword"));
                AppIndependentMethods.clickObject(oBrowser, UsersPage.obj_CreateUser_Button);
                Thread.sleep(2000);
                userName = inputData.get(0).get("user_LastName") + ", " + inputData.get(0).get("user_FirstName");
                if(AppIndependentMethods.verifyElementPresent(oBrowser, By.xpath(String.format(UsersPage.obj_UserName_Link, userName)))){
                    ReportUtils.writeReport(oBrowser, "Screenshot", "The new user is created successful");
                    return userName;
                }else{
                    ReportUtils.writeReport(oBrowser, "Fail", "Failed to create the user");
                    return null;
                }
            }catch(Exception e){
                ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'createUser()' method. "+ e);
                return null;
            }
        }


        /******************************************************************
         * Method Name          : delteUser()
         * Purpose              : to delete the user from actiTime
         * Params               : WebDriver oBrowser
         * Return Type          : boolean
         ******************************************************************/
        public static boolean deleteUser(WebDriver oBrowser, String userName){
            try{
                ReportUtils.writeReport(oBrowser, "Screenshot", "Before deleting the user");
                AppIndependentMethods.clickObject(oBrowser, By.xpath(String.format(UsersPage.obj_UserName_Link, userName)));
                Thread.sleep(2000);
                AppIndependentMethods.clickObject(oBrowser, UsersPage.obj_DeleteUser_Button);
                Thread.sleep(2000);
                oBrowser.switchTo().alert().accept();
                Thread.sleep(2000);

                if(AppIndependentMethods.verifyElementNotPresent(oBrowser, By.xpath(String.format(UsersPage.obj_UserName_Link, userName)))) {
                    ReportUtils.writeReport(oBrowser, "screenshot", "The user is deleted from the actiTime successful");
                    return true;
                }else{
                    ReportUtils.writeReport(oBrowser, "Fail", "Failed to delete the user from actiTime");
                    return false;
                }
            }catch(Exception e){
                ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'deleteUser()' method. "+ e);
                return false;
            }
        }
    }


