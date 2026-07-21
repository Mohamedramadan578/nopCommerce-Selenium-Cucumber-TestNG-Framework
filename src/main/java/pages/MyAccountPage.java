package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyAccountPage extends pagebase{
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//a[contains(text(),'Customer info')]")
    WebElement customerInfo;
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
    @FindBy(id = "save-info-button")
    WebElement saveBtn;
    @FindBy(xpath = "//*[@id=\"Company\"]")
   public WebElement companyName;
    @FindBy(id = "NewsLetterSubscriptions_0__IsActive")
    public WebElement subscribeNewsLetter;
    @FindBy (xpath = "//*[@id=\"bar-notification\"]/div")
    WebElement succMessage;
//address
    @FindBy(xpath = "//*[@id=\"main\"]/div/aside/section/div/ul/li[2]/a")
    WebElement addresses;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[1]")
    WebElement aName;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[2]")
    WebElement aEmail;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[3]")
    WebElement aPhone;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[5]")
    WebElement aCompany;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[6]")
    WebElement  aCountry;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[7]")
    WebElement  aState ;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[8]")
    WebElement   aCity ;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[10]")
    WebElement aAddress;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/ul/li[12]")
    WebElement  aZipCode ;

    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div/button[1]")
    WebElement aEditBtn;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div/button[2]")
    WebElement aDeleteBtn;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[2]/button")
    WebElement aAddNewBtn;


    @FindBy(linkText = "Orders")
    WebElement orders;
    @FindBy(linkText = "Change password")
    WebElement changePassword;
    @FindBy(xpath = "//*[@id=\"OldPassword\"]")
    WebElement oldPassword;
    @FindBy(xpath = "//*[@id=\"NewPassword\"]")
    WebElement newPassword;
    @FindBy(xpath = "//*[@id=\"ConfirmNewPassword\"]")
    WebElement confirmNewPassword;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/form/section[2]/button")
    WebElement ChangePasswordBtn;
    @FindBy(xpath = "//*[@id=\"bar-notification\"]/div/p")
    WebElement succssMessage;

    @FindBy(linkText = "My product reviews")
    WebElement productReview;

public void openCustomerInfo(){customerInfo.click();}
    public void selectMale() {
        if (!genderMale.isSelected()) {
            genderMale.click();
        }
    }
    public void selectFemale() {
        if (!genderFemale.isSelected()) {
            genderFemale.click();
        }
    }
    public boolean isMaleSelected() {
        return genderMale.isSelected();
    }
    public boolean isFemaleSelected() {
        return genderFemale.isSelected();
    }

    public boolean isCustomerInfoVisible() {
        return firstName .isDisplayed() && email.isDisplayed();
    }
    public String getFirstName(){
    return firstName.getAttribute("value");
    }
    public String getLastName(){
        return lastname.getAttribute("value");
    }
    public String getEmail(){
        return email.getAttribute("value");
    }

   public void updateFirstName(String name) {

      // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    //   wait.until(ExpectedConditions.visibilityOf(firstName));

     //  JavascriptExecutor js = (JavascriptExecutor) driver;

     //  js.executeScript("arguments[0].value='';", firstName);   // clear
     //  js.executeScript("arguments[0].value=arguments[1];", firstName, name); // write
       SetText(firstName,name);
   }



    public void updateLastName(String newLName) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(lastname));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", lastname);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", lastname, newLName);
SetText(lastname ,newLName);
    }
    public void updateCompany(String company) throws InterruptedException {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(companyName));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", companyName);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", companyName, company);
        SetText(companyName,company);
    }
    public void toggleNewsletter(boolean subscribe) {
        if (subscribeNewsLetter.isSelected() != subscribe) {
            subscribeNewsLetter.click();
        }
    }
    public void clickSave(){
        //JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("arguments[0].click();", saveBtn);
        ClickButn(saveBtn);
    }
    public boolean isSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(succMessage)).isDisplayed();
    }

    public String getSuccessMessageText() {
        return succMessage.getText().trim();
    }

//AdressInfo

    public void openAddresses() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", addresses);
        js.executeScript("arguments[0].click();", addresses);
    }

    public String getName() {
        return aName.getText().trim();
    }
    public String getaEmail() {
        return aEmail.getText().replace("Email:", "").trim();
    }
    public String getPhone() {
        return aPhone.getText().replace("Phone number:", "").trim();
    }
    public String getCompany() {
        return aCompany.getText().trim();
    }

    // ميثود يرجع البلد
    public String getCountry() {
        return aCountry.getText().trim();
    }

    // ميثود يرجع المدينة
    public String getCity() {
        return aCity.getText().trim();
    }

    // ميثود يرجع الرمز البريدي
    public String getZip() {
        return aZipCode.getText().trim();
    }

    // ميثود يفتح تعديل العنوان
    public void clickEdit() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", aEditBtn);
        js.executeScript("arguments[0].click();",aEditBtn);
    }

    // ميثود يحذف العنوان


    // ميثود يفتح إضافة عنوان جديد
    public void clickAddNew() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", aAddNewBtn);
        js.executeScript("arguments[0].click();",aAddNewBtn);
    }

    public void openChangePassword() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", addresses);
        js.executeScript("arguments[0].click();", changePassword);
    }

    public void OldPassword(String pass) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       // wait.until(ExpectedConditions.visibilityOf(oldPassword));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", oldPassword);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", oldPassword, pass);
        SetText(oldPassword, pass);
    }
    public void ChangePassword(String newPass) {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(newPassword));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", newPassword);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", newPassword, newPass);
        SetText(newPassword, newPass);
    }
    public void ConfirmPassword(String newPass) {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(confirmNewPassword));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", confirmNewPassword);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", confirmNewPassword, newPass);
        SetText(confirmNewPassword, newPass);
    }

    public void clickChangePassword() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", ChangePasswordBtn);
        js.executeScript("arguments[0].click();",ChangePasswordBtn);
    }
    public boolean IsSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(succssMessage)).isDisplayed();
    }

    public String GetSuccessMessageText() {
        return succssMessage.getText().trim();
    }


}
