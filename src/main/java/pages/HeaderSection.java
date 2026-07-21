package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HeaderSection extends pagebase{

    public HeaderSection(WebDriver driver) {
        super(driver);
    }

@FindBy(linkText = "My account")
WebElement MyAccountBtn;
    @FindBy(linkText = "Log out")
    WebElement LogOutBtn;

    public void openLogOutBtn(){LogOutBtn.click();}

    public boolean isLogoutVisible() { return LogOutBtn.isDisplayed(); }
    public void openMyAccountBtn(){
        MyAccountBtn.click();
    }
}


