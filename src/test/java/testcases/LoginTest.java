package testcases;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import util.PropertyUtility;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginWithValidCredential() throws InterruptedException {

        loginPage.setlogin(PropertyUtility.getValue("username"), PropertyUtility.getValue("password"));

        hOmePage.ClicOnPIMOption();
        Thread.sleep(3000);
    }
}
