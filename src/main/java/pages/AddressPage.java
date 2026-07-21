package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.xml.xpath.XPath;
import java.security.cert.X509Certificate;
import java.time.Duration;

public class AddressPage extends pagebase{


    public AddressPage(WebDriver driver) {
        super(driver);
    }

  @FindBy(xpath = "//*[@id=\"Address_Company\"]")
    WebElement eCompany;
@FindBy (xpath = "//*[@id=\"main\"]/div/section/form/div/div[2]/div[2]/button")
WebElement eSaveBtn;
@FindBy(xpath = "//*[@id=\"bar-notification\"]/div")
WebElement eSuccssMessage;
@FindBy(xpath = "//*[@id=\"Address_FirstName\"]")
WebElement eName;
@FindBy(xpath = "//*[@id=\"Address_LastName\"]")
WebElement eLName;
@FindBy(xpath = "//*[@id=\"Address_Email\"]")
WebElement eEmail;
@FindBy (xpath = "//*[@id=\"Address_CountryId\"]")
WebElement eCountry;

@FindBy(xpath = "//*[@id=\"Address_City\"]")
WebElement eCity;
@FindBy(xpath = "//*[@id=\"Address_Address1\"]")
WebElement eAddress1;
@FindBy(xpath = "//*[@id=\"Address_ZipPostalCode\"]")
WebElement eZipCode;
@FindBy(xpath = "//*[@id=\"Address_PhoneNumber\"]")
WebElement ePhone;
@FindBy(xpath = "//*[@id=\"main\"]/div/section/form/div/div[2]/div[2]/button")
WebElement eSaveButton;
@FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div/button[2]")
WebElement DeleteBtn;

    public void EditCompany(String company)  {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(eCompany));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", eCompany);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", eCompany, company);
        SetText(eCompany, company);
    }


    public void clickSave(){
       // JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("arguments[0].click();", eSaveBtn);
        ClickButn(eSaveBtn);
    }

    public boolean isSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(eSuccssMessage)).isDisplayed();
    }

    public String getSuccessMessageText() {
        return eSuccssMessage.getText().trim();
    }
    public void AddName(String name)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(eName));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", eName);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", eName,name);
        SetText(eName,name);
    }
    public void AddLName(String lname)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(eLName));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", eLName);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", eLName,lname);
    SetText(eLName,lname);
    }
    public void AddEmail(String mail)  {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(eEmail));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", eEmail);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", eEmail,mail);
        SetText(eEmail,mail);
        }

    public void selectCountry(String countryName) {
        Select select = new Select(eCountry);
        select.selectByVisibleText(countryName);
    }

    public void AddCity(String city)  {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(eCity));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", eCity);   // clear
     //   js.executeScript("arguments[0].value=arguments[1];", eCity,city);
    SetText(eCity,city);
    }
    public void AddAddress(String address)  {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(eAddress1));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", eAddress1);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", eAddress1,address);
    SetText(eAddress1,address);
    }
    public void AddZip(String code)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(eZipCode));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", eZipCode);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", eZipCode,code);
        SetText(eZipCode,code);
    }
    public void AddPhone(String phone)  {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       // wait.until(ExpectedConditions.visibilityOf(ePhone));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", ePhone);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", ePhone,phone);
    SetText(ePhone,phone);
    }
    public void AddSave(){
       // JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("arguments[0].click();", eSaveButton);
ClickButn(eSaveButton);}

    public void selectCountryJS(String countryName) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "let select = arguments[0]; " +
                        "for (let i = 0; i < select.options.length; i++) { " +
                        "  if (select.options[i].text === arguments[1]) { " +
                        "    select.selectedIndex = i; " +
                        "    select.dispatchEvent(new Event('change')); " +
                        "    break; " +
                        "  } " +
                        "}",
                eCountry, countryName
        );
    }
    public void clickDelete() {
       // JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("arguments[0].click();", DeleteBtn);
        ClickButn(DeleteBtn);
    }
    public void ConfirmDelete(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // ده بيعمل simulate للضغط على OK في الـ confirm
        js.executeScript("window.confirm = function(){return true;};");
         // بعد ما نغير الـ confirm، ندوس على زر Delete
    }











}
