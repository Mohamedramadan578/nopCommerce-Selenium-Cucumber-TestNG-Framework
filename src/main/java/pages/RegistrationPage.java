package pages;

import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends pagebase{
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(id = "gender-male")
    WebElement genderMale;
    @FindBy(id = "gender-female")
    WebElement genderFemale;


    @FindBy (id = "FirstName")
    WebElement firstName;
    @FindBy(id = "LastName")
    WebElement lastname;
    @FindBy(id = "Email")
    WebElement email;
    @FindBy(id = "Password")
    WebElement password;
    @FindBy(id = "ConfirmPassword")
    WebElement confirmPassword;
    @FindBy(id = "register-button")
    WebElement registerBtn;
    public void selectGender(String gender){
      if (gender.equalsIgnoreCase("male")){
          genderMale.click();
      } else if (gender.equalsIgnoreCase("female")){
          genderFemale.click();

      }
    };

    public void registrationData(String gender ,String fname , String lname ,String mail ,String pass ){
selectGender(gender);
firstName.sendKeys(fname);
lastname.sendKeys(lname);
email.sendKeys(mail);
password.sendKeys(pass);
confirmPassword.sendKeys(pass);
        registerBtn.click();
    };
}
