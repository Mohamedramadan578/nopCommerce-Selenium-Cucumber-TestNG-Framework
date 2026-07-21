package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class pagebase {

public WebDriver driver;
public pagebase( WebDriver driver){
    this.driver=driver;
    PageFactory.initElements(driver ,this);
};

    @FindBy(id = "small-searchterms")
    WebElement searchBox;
    @FindBy(xpath = "//*[@id=\"small-search-box-form\"]/button")
    WebElement searchBtn;
    @FindBy(linkText = "laptop macBook pro")
    WebElement productTitle;
    public void searchFor(String product){
        searchBox.clear();
        searchBox.sendKeys(product);
       // searchBtn.click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",searchBtn);
    }
public void ClickButn(WebElement Btn){

    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].click();",Btn);

}
public void SetText(WebElement element,String text){
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOf(element));

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript("arguments[0].value='';",element );   // clear
    js.executeScript("arguments[0].value=arguments[1];",element , text);


}



}
