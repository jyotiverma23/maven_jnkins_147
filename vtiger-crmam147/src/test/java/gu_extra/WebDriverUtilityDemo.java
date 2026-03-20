package gu_extra;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Professional WebDriver Utility Class
 * Contains reusable methods for Selenium Automation
 */
public class WebDriverUtilityDemo {

    // Private constructor to prevent object creation
    private WebDriverUtilityDemo() {}

    // ============================
    // COMMON OBJECTS
    // ============================

    private static Actions getActions(WebDriver driver) {
        return new Actions(driver);
    }

    private static JavascriptExecutor getJS(WebDriver driver) {
        return (JavascriptExecutor) driver;
    }

    private static WebDriverWait getWait(WebDriver driver, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    // ============================
    // BROWSER METHODS
    // ============================

    public static void maximize(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public static void fullScreen(WebDriver driver) {
        driver.manage().window().fullscreen();
    }

    public static void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public static void refresh(WebDriver driver) {
        driver.navigate().refresh();
    }

    public static void back(WebDriver driver) {
        driver.navigate().back();
    }

    public static void forward(WebDriver driver) {
        driver.navigate().forward();
    }

    public static void closeBrowser(WebDriver driver) {
        driver.quit();
    }

    // ============================
    // ELEMENT ACTIONS
    // ============================

    public static void click(WebElement element) {
        element.click();
    }

    public static void sendKeys(WebElement element, String value) {
        element.clear();
        element.sendKeys(value);
    }

    public static String getText(WebElement element) {
        return element.getText();
    }

    public static String getAttribute(WebElement element, String attr) {
        return element.getAttribute(attr);
    }

    public static boolean isDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    // ============================
    // DROPDOWN METHODS
    // ============================

    public static void selectByText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public static void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public static void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    // ============================
    // MOUSE ACTIONS
    // ============================

    public static void hover(WebDriver driver, WebElement element) {
        getActions(driver).moveToElement(element).perform();
    }

    public static void rightClick(WebDriver driver, WebElement element) {
        getActions(driver).contextClick(element).perform();
    }

    public static void doubleClick(WebDriver driver, WebElement element) {
        getActions(driver).doubleClick(element).perform();
    }

    public static void clickAndHold(WebDriver driver, WebElement element) {
        getActions(driver).clickAndHold(element).perform();
    }

    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
        getActions(driver).dragAndDrop(source, target).perform();
    }

    // ============================
    // WAIT METHODS
    // ============================

    public static void waitForElementVisible(WebDriver driver, WebElement element, int seconds) {
        getWait(driver, seconds).until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementClickable(WebDriver driver, WebElement element, int seconds) {
        getWait(driver, seconds).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void waitForTitleContains(WebDriver driver, String title, int seconds) {
        getWait(driver, seconds).until(ExpectedConditions.titleContains(title));
    }

    // ============================
    // SCROLL METHODS
    // ============================

    public static void scrollIntoView(WebDriver driver, WebElement element) {
        getJS(driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public static void scrollByOffset(WebDriver driver, int x, int y) {
        getJS(driver).executeScript("window.scrollBy(arguments[0],arguments[1]);", x, y);
    }

    // ============================
    // JAVASCRIPT METHODS
    // ============================

    public static void jsClick(WebDriver driver, WebElement element) {
        getJS(driver).executeScript("arguments[0].click();", element);
    }

    public static void jsSendKeys(WebDriver driver, WebElement element, String value) {
        getJS(driver).executeScript("arguments[0].value=arguments[1];", element, value);
    }

    // ============================
    // SCREENSHOT METHODS
    // ============================

    public static void takePageScreenshot(WebDriver driver, String path) throws IOException {

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved at: " + path);
    }

    public static void takeElementScreenshot(WebElement element, String path) throws IOException {

        File src = element.getScreenshotAs(OutputType.FILE);

        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Element Screenshot saved at: " + path);
    }

    // ============================
    // WINDOW HANDLING
    // ============================

    public static void switchToWindowByTitle(WebDriver driver, String title) {

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            driver.switchTo().window(window);

            if (driver.getTitle().contains(title)) {
                break;
            }
        }
    }

    public static void switchToWindowByURL(WebDriver driver, String url) {

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            driver.switchTo().window(window);

            if (driver.getCurrentUrl().contains(url)) {
                break;
            }
        }
    }

    public static void closeAllChildWindows(WebDriver driver) {

        String parent = driver.getWindowHandle();

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parent)) {

                driver.switchTo().window(window);

                driver.close();
            }
        }

        driver.switchTo().window(parent);
    }

}