package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class searchTest  extends testBase{

    HomePage  HomePage;


@Test
public void userSearch(){
    HomePage = new  HomePage(driver);
    HomePage.searchFor("laptop macBook pro");


}

}
