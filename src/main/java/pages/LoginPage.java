package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import util.WaitUtility;

public class LoginPage {

    public static WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='username']")
    WebElement usernametextbox;
    @FindBy(xpath = "//input[@name='password']")
    WebElement passwordtextbox;
    @FindBy(xpath = "//button[@type='submit']")
    WebElement logibbtn;

    public void setlogin(String userName, String password) {
        WaitUtility.waitUntilVisible(driver, usernametextbox);
        usernametextbox.sendKeys(userName);
        WaitUtility.waitUntilVisible(driver, passwordtextbox);
        passwordtextbox.sendKeys(password);
        WaitUtility.waitUntilElementToBeClick(driver, logibbtn);

    }

}
