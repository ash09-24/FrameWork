package pages;

import org.openqa.selenium.By;

public class HomePage {
    public static By obj_SaveChanges_Button = By.xpath("//span/input[@value='Save Changes']");
    public static By obj_Shortcut_Dialog = By.xpath("//div[@style='display: block;']");
    public static By obj_Shortcut_Close_Button = By.id("gettingStartedShortcutsMenuCloseId");
    public static By obj_Logout_Link = By.xpath("//a[@id='logoutLink']");
}
