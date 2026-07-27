package stepDefinition;


import baseclass.UserFunctionalityBaseClass;
import driver.CucumberTestRunner;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class UserFunctionalityStepDefinition extends CucumberTestRunner {
    @And("Verify create user functionality in actiTime")
    public void verifyCreateUserFunctionalityInActiTime(DataTable dataTable) {
        newUserName = UserFunctionalityBaseClass.createUser(oBrowser, dataTable);
        Assert.assertNotNull(newUserName, "Failed to create the new user");
    }

    @Then("Verify delete user functionality in actiTime")
    public void verifyDeleteUserFunctionalityInActiTime() {
        Assert.assertTrue(UserFunctionalityBaseClass.deleteUser(oBrowser, newUserName));
    }
}
