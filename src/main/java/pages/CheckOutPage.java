package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckOutPage extends pagebase{
    public CheckOutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//*[@id=\"BillingNewAddress_FirstName\"]")
    WebElement firstName;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_LastName\"]")
    WebElement lastname;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_Email\"]")
    WebElement email;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_Company\"]")
    WebElement companyName;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_CountryId\"]")
    WebElement country;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_StateProvinceId\"]")
    WebElement state;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_City\"]")
    WebElement city;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_Address1\"]")
    WebElement address1 ;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_ZipPostalCode\"]")
    WebElement zipCode ;
    @FindBy(xpath = "//*[@id=\"BillingNewAddress_PhoneNumber\"]")
    WebElement PhoneNumber;
    @FindBy(xpath = "//*[@id=\"billing-buttons-container\"]/button[2]")
    WebElement conBtn;
@FindBy(xpath = "//*[@id=\"shipping-method-buttons-container\"]/button")
WebElement ShippingMethodCont;
    @FindBy(xpath = "//*[@id=\"payment-method-buttons-container\"]/button")
    WebElement PaymentMethodCont;
@FindBy(xpath = "//*[@id=\"payment-info-buttons-container\"]/button")
WebElement PaymentInfoCont;
@FindBy(xpath = "//*[@id=\"confirm-order-buttons-container\"]/button")
WebElement ConfirmBtn;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div/div[2]/button")
    WebElement ContinueBtn;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div/h2")
    WebElement SucssfulMessage;







    public void updateFirstName(String name) {

       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //wait.until(ExpectedConditions.visibilityOf(firstName));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

        //js.executeScript("arguments[0].value='';", firstName);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", firstName, name); // write

        SetText(firstName, name);
    }



    public void updateLastName(String newLName) {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(lastname));

     //   JavascriptExecutor js = (JavascriptExecutor) driver;

     //   js.executeScript("arguments[0].value='';", lastname);   // clear
     //   js.executeScript("arguments[0].value=arguments[1];", lastname, newLName);
        SetText(lastname, newLName);
    }
    public void updateCompany(String company) throws InterruptedException {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(companyName));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

      //  js.executeScript("arguments[0].value='';", companyName);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", companyName, company);
        SetText(companyName, company);
    }
    public void updateEmail(String mail) {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(email));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", email);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", email, mail);
        SetText(email, mail);
    }
    public void updatecity(String name) {
     //   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(city));

     //   JavascriptExecutor js = (JavascriptExecutor) driver;

     //   js.executeScript("arguments[0].value='';", city);   // clear
     //   js.executeScript("arguments[0].value=arguments[1];", city, name);
        SetText(city, name);
    }
    public void AddAddress(String address)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(address1));

      //  JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", address1);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", address1,address);
        SetText(address1,address);

    }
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
                country, countryName
        );
    }

    public void selectState(String countryName) {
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
                state, countryName
        );
    }
    public void AddZip(String code)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     //   wait.until(ExpectedConditions.visibilityOf(zipCode));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';", zipCode);   // clear
       // js.executeScript("arguments[0].value=arguments[1];", zipCode,code);
        SetText(zipCode,code);

    }
    public void AddPhone(String phone)  {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.visibilityOf(PhoneNumber));

       // JavascriptExecutor js = (JavascriptExecutor) driver;

       // js.executeScript("arguments[0].value='';",PhoneNumber);   // clear
      //  js.executeScript("arguments[0].value=arguments[1];", PhoneNumber,phone);
        SetText(PhoneNumber,phone);
          }

    public void clickContinue(){
        ClickButn(conBtn);
    }
    public void clickShippingMethodCont(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(ShippingMethodCont));
        ClickButn(ShippingMethodCont);
    }
    public void clickPaymentMethodCont(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(PaymentMethodCont));
        ClickButn(PaymentMethodCont);
    }
    public void clickPaymentInfoCont(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(PaymentInfoCont));
        ClickButn(PaymentInfoCont);
    }
    public void clickConfirm(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(ConfirmBtn));
        ClickButn(ConfirmBtn);
    }
    public boolean IsSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(SucssfulMessage)).isDisplayed();
    }

    public String GetSuccessMessageText() {
        return SucssfulMessage.getText().trim();
    }
    public void clickLastContinueBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(ContinueBtn));
        ClickButn(ContinueBtn);

    }



}
