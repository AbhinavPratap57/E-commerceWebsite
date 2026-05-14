package com.Base;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ================== WAIT METHODS ==================

    // Wait for visibility
    public WebElement waitForVisibility(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            System.out.println(elementName + " is visible");
            return element;
        } catch (Exception e) {
            System.out.println(elementName + " is NOT visible");
            throw e;
        }
    }

    // Wait for clickability
    public WebElement waitForClickability(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            System.out.println(elementName + " is clickable");
            return element;
        } catch (Exception e) {
            System.out.println(elementName + " is NOT clickable");
            throw e;
        }
    }

    // Wait for invisibility
    public boolean waitForInvisibility(WebElement element, String elementName) {
        try {
            boolean result = wait.until(ExpectedConditions.invisibilityOf(element));
            System.out.println(elementName + " is invisible");
            return result;
        } catch (Exception e) {
            System.out.println(elementName + " is still visible");
            return false;
        }
    }

    // ================== ACTION METHODS ==================

    // Click
    public void click(WebElement element, String elementName) {
        try {
            waitForClickability(element, elementName);
            element.click();
            System.out.println(elementName + " is clicked successfully");
        } catch (Exception e) {
        	
        	
            System.out.println(elementName + " click FAILED");
            System.out.println("Exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // SendKeys
    public void sendKeys(WebElement element, String value, String elementName) {
        try {
            waitForVisibility(element, elementName);
            element.clear();
            element.sendKeys(value);
            System.out.println(value + " entered in " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to enter value in " + elementName);
        }
    }

    // Clear
    public void clear(WebElement element, String elementName) {
        try {
            waitForVisibility(element, elementName);
            element.clear();
            System.out.println(elementName + " is cleared");
        } catch (Exception e) {
            System.out.println("Unable to clear " + elementName);
        }
    }

    // Get Text
    public String getText(WebElement element, String elementName) {
        try {
            waitForVisibility(element, elementName);
            String text = element.getText();
            System.out.println("Text from " + elementName + " is: " + text);
            return text;
        } catch (Exception e) {
            System.out.println("Unable to get text from " + elementName);
            return null;
        }
    }

    // Scroll to specific element
    public void scrollToElement(WebElement element, String elementName) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println("Scrolled to element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to scroll to element: " + elementName);
            e.printStackTrace();
        }
    }

    // Scroll down by pixels
    public void scrollDown(int pixels) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0," + pixels + ")");
            System.out.println("Scrolled down by " + pixels + " pixels");
        } catch (Exception e) {
            System.out.println("Unable to scroll down");
            e.printStackTrace();
        }
    }

    // Scroll up by pixels
    public void scrollUp(int pixels) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,-" + pixels + ")");
            System.out.println("Scrolled up by " + pixels + " pixels");
        } catch (Exception e) {
            System.out.println("Unable to scroll up");
            e.printStackTrace();
        }
    }

    // Scroll to bottom of page
    public void scrollToBottom() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            System.out.println("Scrolled to bottom");
        } catch (Exception e) {
            System.out.println("Unable to scroll to bottom");
            e.printStackTrace();
        }
    }

    // Scroll to top of page
    public void scrollToTop() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, 0)");
            System.out.println("Scrolled to top");
        } catch (Exception e) {
            System.out.println("Unable to scroll to top");
            e.printStackTrace();
        }
        }
    // ================== EXTRA UTIL METHODS ==================

    // Check if displayed
    public boolean isDisplayed(WebElement element, String elementName) {
        try {
            waitForVisibility(element, elementName);
            return element.isDisplayed();
        } catch (Exception e) {
//        	throw new RuntimeException(e);
            System.out.println(elementName + " is NOT displayed");
//            return false;
        	throw new RuntimeException(e);
        }
    }
}