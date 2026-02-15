package base;

import org.testng.annotations.*;

import pages.*;
import testbase.WebTestBase;

public class BaseTest extends WebTestBase {
    public HomePage hOmePage;
    public LoginPage loginPage;


    @BeforeMethod
    public  void setUp(){
        initilisation();
        hOmePage=new HomePage(driver);
        loginPage=new LoginPage(driver);

    }
    @AfterMethod
    public  void tearDown(){
       driver.quit();
    }
}
