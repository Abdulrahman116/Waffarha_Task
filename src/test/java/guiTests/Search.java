package guiTests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.HomePage;



public class Search extends BaseTests {

    String TestNg = "TestNg";


    @Test
    public void testSearchSuccessfully(){

        HomePage homePage = new HomePage(driver);
        homePage.insertTestNG(TestNg);
        Assert.assertTrue(homePage.isDisplayed());
    }
}


