package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends pagebase{


    public HomePage(WebDriver driver) {
        super(driver);
    }
    @FindBy(linkText = "Register")
    WebElement RegisterBtn;
    @FindBy(linkText = "Log in")
    WebElement LoginBtn;
    public boolean isLoginVisible() {
        return LoginBtn.isDisplayed();}




    public void openRegisterBtn(){
        RegisterBtn.click();
    }
    public void openLoginBtn(){
        LoginBtn.click();
    }

}
