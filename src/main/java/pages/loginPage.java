package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends pagebase{
    public loginPage(WebDriver driver) {
        super(driver);
    }
@FindBy(id = "Email")
    WebElement Email;
    @FindBy(id = "Password")
    WebElement password;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div[2]/form/div[2]/button")
    WebElement loginBtn;


    public void loginData(String mail,String pass){
        Email.sendKeys(mail);
        password.sendKeys(pass);
        loginBtn.click();
    }

}
