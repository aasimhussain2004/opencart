package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }
    
    @FindBy(xpath="//h2[normalize-space()='My Account']")
    WebElement myAccountHeader;
    
    @FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
    WebElement logoutLink;
    
    // FIX: Renamed this method to match your Test Case
    // It now contains the real try-catch logic
    public boolean isMyAccountPageExists() {
        try {
            return myAccountHeader.isDisplayed();
        } catch(Exception e) {
            return false;
        }
    }
    
    public void clickLogout() {
        logoutLink.click();
    }
}