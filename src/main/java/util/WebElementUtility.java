package util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebElementUtility {

    public static WebDriver driver;

    public static boolean elementIsDisplayed(WebDriver driver, WebElement element) {
        WaitUtility.waitUntilVisible(driver, element);
        return element.isDisplayed();
    }

    public static boolean elementIsSelect(WebDriver driver, WebElement element) {
        WaitUtility.waitUntilVisible(driver, element);
        return element.isSelected();
    }

    public static boolean elementIsEnable(WebDriver driver, WebElement element) {
        WaitUtility.waitUntilVisible(driver, element);
        return element.isEnabled();
    }
    public static String getTextofElement(WebDriver driver, WebElement element) {
        WaitUtility.waitUntilVisible(driver, element);
        return element.getText();
    }
}
