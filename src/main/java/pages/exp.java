package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class exp extends pagebase{
    public exp(WebDriver driver) {
        super(driver);

    }

    @FindBy(xpath = "//*[@id=\"FirstName\"]")
    WebElement fn;

    @FindBy(xpath = "//*[@id=\"main\"]/div/aside/section/div/ul/li[2]/a")
    WebElement addresses;

   // public void updateFn(String nam) throws InterruptedException {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  wait.until(ExpectedConditions.elementToBeClickable(fn));
       // fn.clear();
     //   Thread.sleep(500);
        //fn.sendKeys(nam);
       // Thread.sleep(500);
   // }

    public void updateFn(String name) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(fn));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].value='';", fn);   // clear
        js.executeScript("arguments[0].value=arguments[1];", fn, name); // write
    }
    public void openAddresses() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", addresses);
        js.executeScript("arguments[0].click();", addresses);

      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       // wait.until(ExpectedConditions.elementToBeClickable(addresses));
       // addresses.click();
    }
}
