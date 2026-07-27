package stepDefinition;


import baseclass.LoginLogoutBaseClass;
import common.AppDependentMethods;
import driver.CucumberTestRunner;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import reports.ReportUtils;
import java.util.List;
import java.util.Map;

public class LoginLogoutStepDefinition extends CucumberTestRunner {
        @Given("Verify user navigates the URL successful")
        public void verifyUserNavigatesTheURLSuccessful() {
            Assert.assertTrue(AppDependentMethods.navigateURL(oBrowser, propData.get("appURL")));
        }

        @Then("Verify user login to actiTime successful")
        public void verifyUserLoginToActiTimeSuccessful(DataTable dataTable) {
            List<Map<String, String>> inputData = null;
            try{
                inputData = dataTable.asMaps(String.class, String.class);
                Assert.assertTrue(LoginLogoutBaseClass.loginToActiTime(oBrowser, inputData.get(0).get("userName"), inputData.get(0).get("password")));
            }catch(Exception e){
                ReportUtils.writeReport(oBrowser, "Exception", "Exception in 'verifyUserLoginToActiTimeSuccessful()' method. "+e);
            }
        }

        @And("Verify user logout from the actiTime")
        public void verifyUserLogoutFromTheActiTime() {
            Assert.assertTrue(LoginLogoutBaseClass.logoutFromActiTime(oBrowser));
        }
    }

