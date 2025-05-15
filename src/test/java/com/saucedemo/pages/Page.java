package com.saucedemo.pages;

import com.google.common.util.concurrent.Uninterruptibles;
import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.helperUtilities.javaScript.JavaScriptHelper;
import com.saucedemo.helperUtilities.navigation.NavigateToNewTab;
import com.saucedemo.helperUtilities.webElement.WebElementOrderChecker;
import com.saucedemo.helperUtilities.webElement.WebElementOrderCheckerImpl;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class Page {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    Actions actions = new Actions(WebDrv.getInstance().getWebDriver());
    VerificationHelper verificationHelper = new VerificationHelper();
    private WebDriver driver = WebDrv.getInstance().getWebDriver();
    CheckoutYourInformationPage checkoutYourInformationPage = PageFactory.initElements(driver, CheckoutYourInformationPage.class);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));


    @FindBy(css = ".login_logo")
    private WebElement logo;

    @FindBy(xpath = ".//*")
    private WebElement pageContent;

    @FindBy(css = ".subheader")
    private WebElement subHeader;

    public static void assertElementExist(By locator) {
        try {
            getElement(locator);
        } catch (org.openqa.selenium.NoSuchElementException e) {
            Assert.fail("This element should exist.");
        }
    }

    public static void assertTextDisplayedOnThePage(String str) {
        assertElementExist(By.xpath("//*[normalize-space(.)='" + str + "']"));
    }

    public static WebElement getElement(By locator) {
        return WebDrv.getInstance().getWebDriver().findElement(locator);
    }

    public void assertOnHeadingText(String headingText) {
        assertTextDisplayedOnThePage(headingText);
        log.info("Verified that the heading text is correct.");
    }

    public boolean verifyPageContentByText(String expectedText) {
        try {
            WebElement body = WebDrv.getInstance().getWebDriver().findElement(By.cssSelector("*"));
            return body.getText().contains(expectedText);
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getArrayListOfStringWithCommaSeparated(String fieldNames) {
        List<String> errorIds = new ArrayList<>();
        if (fieldNames.contains(",")) {
            errorIds = Arrays.asList(fieldNames.split(","));
        } else {
            errorIds.add(fieldNames);
        }
        return errorIds;
    }

    public void navigateTo(String url) {
        WebDrv.getInstance().getWebDriver().navigate().to(url);
        log.info("Navigating to URL: " + url);
    }

    public void assertElementDoesNotExist(By locator) {
        try {
            getElement(locator);
            Assert.fail("This element should not exist.");
        } catch (org.openqa.selenium.NoSuchElementException e) {
            Assert.assertTrue(true);
        }
    }

    public CheckoutOverviewPage clickContinue() {
        checkoutYourInformationPage.clickOnContinueButton();
        return new CheckoutOverviewPage();
    }

    public boolean isPageFullyLoaded() {
        String state = (String) tryJavascript("return document.readyState;");
        return state.matches("complete|loaded|interactive");
    }

    public void waitForLoad() {
        ExpectedCondition<Boolean> pageLoadCondition = wd -> {
            assert wd != null;
            return "complete".equals(((JavascriptExecutor) wd).executeScript("return document.readyState"));
        };
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.explicitWait));
        wait.until(pageLoadCondition);
        WebDrv.getInstance().getWebDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalVarsHelper.DEFAULT_IMPLICIT_TIMEOUT));
    }

    public void checkPageIsReady(int loopCount) {
        ExpectedCondition<Boolean> pageLoadCondition = new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return Objects.equals(((JavascriptExecutor) WebDrv.getInstance().getWebDriver()).executeScript("return document.readyState"), "complete");
            }
        };
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.explicitWait));
        wait.until(pageLoadCondition);
    }

    public boolean isLinkDisplayed(String linkText) {
        return !WebDrv.getInstance().getWebDriver().findElements(By.linkText(linkText)).isEmpty();
    }

    public void waitAndClick(WebElement element) {
        element.click();
        isPageFullyLoaded();
    }

    public boolean isLogoIsDisplayed() {
        return verificationHelper.isDisplayed(logo);

    }

    public String getLogoText() {
        return verificationHelper.getText(logo);

    }

    public boolean isThisPageSubHeaderDisplayed() {
        return verificationHelper.isDisplayed(subHeader);
    }

    public String getThisPageSubHeaderText() {
        return verificationHelper.getText(subHeader);
    }

    public void clickLogoImage() {
        logo.click();
    }

    public String getThisPageTitle() {
        log.info("Page title: " + WebDrv.getInstance().getWebDriver().getTitle());
        return WebDrv.getInstance().getWebDriver().getTitle();
    }

    public String getThisPageUrl() {
        log.info("Page url: " + WebDrv.getInstance().getWebDriver().getCurrentUrl());
        //return WebDrv.getInstance().getWebDriver().getCurrentUrl();
        return verificationHelper.getCurrentPageUrl();
    }

    public void moveToElementAndClick(WebElement element) {
        Actions actions = new Actions(WebDrv.getInstance().getWebDriver());
        actions.moveToElement(element).click().build().perform();
        log.info("Moved to element and clicked on it");
    }

    public void moveToTheElement(WebElement element) {
        Actions actions = new Actions(WebDrv.getInstance().getWebDriver());
        actions.moveToElement(element).build().perform();
        Uninterruptibles.sleepUninterruptibly(Duration.ofMillis(500));
    }

    public WebElement waitForVisibilityOfElement(WebElement element, long durationInSeconds) {
        WebElement webElement = null;
        try {
            WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(durationInSeconds));
            webElement = wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return webElement;
    }

    public void waitForElementInvisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.explicitWait));
        wait.until(ExpectedConditions.invisibilityOf(element));
        log.info("Element is invisible: " + element.getText());
    }

    public void clickAnItemFromListByText(List<WebElement> elements, String itemText) {
        WebElement element = elements.stream().parallel().filter(e -> e.getText().equalsIgnoreCase(itemText)).findFirst().orElseThrow(() -> new RuntimeException("Element with text" + itemText + " not present"));
        element.click();
        log.info("Clicked on an item: " + itemText);
    }

    public void clickAnElementMatchingText(List<WebElement> elements, String itemText) {
        WebElement element = elements.stream().parallel().filter(e -> e.getText().equalsIgnoreCase(itemText)).findFirst().orElseThrow(() -> new RuntimeException("Element with text" + itemText + " not present"));
        element.click();
    }

    public void clickAnyElementMatchingText(List<WebElement> elements, Predicate<WebElement> predicate) {
        WebElement element = elements.stream().parallel().filter(predicate).findFirst().orElseThrow(() -> new RuntimeException("Element not present"));
        element.click();
    }

    public void ScrollToElementWaitUntilDisplayedAndClick(WebElement element) {
        try {
            new JavaScriptHelper().scrollIntoView(element);
            WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));
            wait.until(ExpectedConditions.visibilityOf(element));
            element.click();
            log.info("Clicked on element");
        } catch (Exception e) {
            log.error("Error while scrolling to element and clicking: ", e);
        }

    }

    public void waitUntilDisplayedAndClick(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));
            wait.until(ExpectedConditions.visibilityOf(element));
            new VerificationHelper().isDisplayed(element);
            element.click();
            log.info("Clicked on element");
        } catch (Exception e) {
            log.error("Error while scrolling to element and clicking: ", e);
        }
    }

    public void switchToNextTab() {
        ArrayList<String> tabs = new ArrayList<String>(WebDrv.getInstance().getWebDriver().getWindowHandles());
        WebDrv.getInstance().getWebDriver().switchTo().window(tabs.get(1));
    }

    public void switchToPreviousTab() {
        ArrayList<String> tabs = new ArrayList<String>(WebDrv.getInstance().getWebDriver().getWindowHandles());
        WebDrv.getInstance().getWebDriver().switchTo().window(tabs.get(0));
    }

    public void switchToParentWindow() {
        WebDrv.getInstance().getWebDriver().switchTo().defaultContent();

    }

    public void fileUpload(String filePath, WebElement element) {
        String path = System.getProperty("users.dir") + "\\testData\\" + "FilePaths";
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(5));
        element.sendKeys(path);
    }

    public boolean isExpectedPageContentPresentAndVisible(String expectedPageContent) {
        try {
            WebElement element = WebDrv.getInstance().getWebDriver().findElement(By.xpath("//*[contains(text(),'" + expectedPageContent + "')]"));

            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            log.error("Page content text verification failed: " + e.getMessage());
            return false;
        }
    }

    public boolean verifyPageContentText(String pageText) {
        log.info("Page content text verification result: " + pageText);
        return verifyElementByText(pageText);
    }

    public boolean verifyElementByText(String text) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='" + text + "']")));
            log.info("Verifying element with text: " + text);
            if (element.isDisplayed()) {
                log.info("Element verified successfully with text: " + text);
                return true;
            } else {
                log.warn("Element with text '" + text + "' is not displayed.");
                return false;
            }
        } catch (Exception e) {
            log.error("Element verification by text failed: " + e.getMessage());
            return false;
        }
    }

    public void clickElementByText(List<WebElement> elements, String targetText) {
        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("List of WebElements cannot be null or empty.");
        }
        if (targetText == null || targetText.trim().isEmpty()) {
            throw new IllegalArgumentException("Target text cannot be null or empty.");
        }
        boolean found = false;
        for (WebElement element : elements) {
            wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            String elementText = element.getText().trim(); // Trim for whitespace robustness
            if (elementText.equals(targetText)) {
                wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(10)); // Wait for the element to be clickable before clicking.
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("No element found with the text: " + targetText);
        }
    }

    public void clickElementByText(By locator, String targetText) {
        if (locator == null) {
            throw new IllegalArgumentException("Locator cannot be null.");
        }
        if (targetText == null || targetText.trim().isEmpty()) {
            throw new IllegalArgumentException("Target text cannot be null or empty.");
        }
        List<WebElement> elements = WebDrv.getInstance().getWebDriver().findElements(locator);
        clickElementByText(elements, targetText);
    }

    public boolean isElementPresentAndDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            log.error("Element not found or stale: " + e.getMessage());
            return false;
        }
    }

    public boolean areElementsPresentAndDisplayed(List<WebElement> elements) {
        for (WebElement element : elements) {
            if (!isElementPresentAndDisplayed(element)) {
                return false;
            }
        }
        return true;
    }

    public void switchToNewWindow() {
        String originalWindow = WebDrv.getInstance().getWebDriver().getWindowHandle();
        Set<String> allWindows = WebDrv.getInstance().getWebDriver().getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(originalWindow)) {
                WebDrv.getInstance().getWebDriver().switchTo().window(window);
                log.info("Switched to new window: " + window);
                break;
            }
        }
    }

    public void hoverAndClickChildByText(WebElement parentElement, List<WebElement> childElements, String targetText) {
        if (parentElement == null) {
            throw new IllegalArgumentException("Parent element cannot be null.");
        }
        if (childElements == null || childElements.isEmpty()) {
            throw new IllegalArgumentException("List of child elements cannot be null or empty.");
        }
        if (targetText == null || targetText.trim().isEmpty()) {
            throw new IllegalArgumentException("Target text cannot be null or empty.");
        }
        Actions actions = new Actions(WebDrv.getInstance().getWebDriver());
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(parentElement));
            actions.moveToElement(parentElement).perform();
            log.info("Hovered over element: " + parentElement);
            boolean found = false;
            for (WebElement childElement : childElements) {
                wait.until(ExpectedConditions.visibilityOf(childElement));
                String childText = childElement.getText().trim();
                if (childText.equals(targetText)) {
                    actions.moveToElement(childElement).perform();
                    log.info("Moved to child element with text: " + targetText);
                    wait.until(ExpectedConditions.elementToBeClickable(childElement));
                    childElement.click();
                    log.info("Clicked on child element with text: " + targetText);
                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new IllegalArgumentException("No child element found with the text: '" + targetText + "'");
            }
        } catch (NoSuchElementException e) {
            log.error("Element not found during hover or click: " + e.getMessage(), e);
            throw e;
        } catch (StaleElementReferenceException e) {
            log.error("Element got stale while trying to interact with it" + e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            log.error("An error occurred during hover and click: " + e.getMessage(), e);
            throw e;
        }
    }

    public synchronized Object tryJavascript(String script, Object... args) {
        try {
            return execJavascript(script, args);
        } catch (Exception ignore) {
            return "";
        }
    }

    public synchronized Object execJavascript(String script, Object... args) {
        JavascriptExecutor scriptExe = ((JavascriptExecutor) WebDrv.getInstance().getWebDriver());
        return scriptExe.executeScript(script, args);
    }

    public void hoverOverElement(WebElement element) {
        Actions actions = new Actions(WebDrv.getInstance().getWebDriver());
        actions.moveToElement(element).perform();
        log.info("Hovered over element: " + element);
    }

    public void click(WebElement element) {
        element.click();
        log.info("Clicked on element: " + element);
    }

    public void sendKeys(WebElement element, String keys) {
        element.clear();
        element.sendKeys(keys);
        log.info("Sent keys to element: " + element + " | Keys: " + keys);
    }

    public void executeJavaScript(String script) {
        JavascriptExecutor js = (JavascriptExecutor) WebDrv.getInstance().getWebDriver();
        js.executeScript(script);
        log.info("Executed JavaScript: " + script);
    }

    public void switchToIframe(WebElement iframe) {
        WebDrv.getInstance().getWebDriver().switchTo().frame(iframe);
        log.info("Switched to iframe: " + iframe);
    }

    public void uploadFile(WebElement uploadElement, String filePath) {
        uploadElement.sendKeys(filePath);
        log.info("Uploaded file: " + filePath);
    }

    public List<WebElement> getElements(List<WebElement> elements) {
        log.info("Retrieved list of elements");
        return elements;
    }

    public void clickWithWait(WebElement element) {
        click(element);
    }

    // --- Element Interaction ---

    public void hoverAndClick(By by) {
        hoverOverElement(by);
        click(by);
    }

    public String getCurrentWindowHandle() {
        return WebDrv.getInstance().getWebDriver().getWindowHandle();
    }

    public WebElement findElement(By by) {
        log.info("Finding element: " + by);
        return wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    public List<WebElement> findElements(By by) {
        log.info("Finding elements: " + by);
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(by));
    }

    public void click(By by) {
        log.info("Clicking on element: " + by);
        WebElement element = findElement(by);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void sendKeys(By by, String text) {
        log.info("Sending keys to element: " + by + " with text: " + text);
        WebElement element = findElement(by);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By by) {
        log.info("Getting text from element: " + by);
        return findElement(by).getText();
    }

    public boolean isDisplayed(By by) {
        log.info("Checking if element is displayed: " + by);
        try {
            return findElement(by).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            log.error("Element not displayed: " + by, e);
            return false;
        }
    }

    public boolean isEnabled(By by) {
        log.info("Checking if element is enabled: " + by);
        try {
            return findElement(by).isEnabled();
        } catch (NoSuchElementException | TimeoutException e) {
            log.error("Element not enabled: " + by, e);
            return false;
        }
    }

    public boolean isSelected(By by) {
        log.info("Checking if element is selected: " + by);
        try {
            return findElement(by).isSelected();
        } catch (NoSuchElementException | TimeoutException e) {
            log.error("Element not selected: " + by, e);
            return false;
        }
    }

    public void clear(By by) {
        log.info("Clearing element: " + by);
        findElement(by).clear();
    }

    // --- Waits ---

    public String getAttribute(By by, String attributeName) {
        log.info("Getting attribute: " + attributeName + " from element: " + by);
        return findElement(by).getDomAttribute(attributeName);
    }

    public String getCssValue(By by, String propertyName) {
        log.info("Getting CSS value: " + propertyName + " from element: " + by);
        return findElement(by).getCssValue(propertyName);
    }

    public void waitForElementToBeVisible(By by) {
        log.info("Waiting for element to be visible: " + by);
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void waitForElementToBeClickable(By by) {
        log.info("Waiting for element to be clickable: " + by);
        wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public void waitForElementToBeInvisible(By by) {
        log.info("Waiting for element to be invisible: " + by);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    public void waitForTextToBePresentInElement(By by, String text) {
        log.info("Waiting for text: " + text + " to be present in element: " + by);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(by, text));
    }

    public void waitForUrlContains(String text) {
        log.info("Waiting for URL to contain: " + text);
        wait.until(ExpectedConditions.urlContains(text));
    }

    public void waitForUrlToBe(String url) {
        log.info("Waiting for URL to be: " + url);
        wait.until(ExpectedConditions.urlToBe(url));
    }

    public void waitForTitleContains(String title) {
        log.info("Waiting for title to contain: " + title);
        wait.until(ExpectedConditions.titleContains(title));
    }

    public void waitForTitleIs(String title) {
        log.info("Waiting for title to be: " + title);
        wait.until(ExpectedConditions.titleIs(title));
    }

    public void waitForNumberOfElementsToBe(By by, int number) {
        log.info("Waiting for number of elements to be: " + number + " for locator: " + by);
        wait.until(ExpectedConditions.numberOfElementsToBe(by, number));
    }

    public void waitForNumberOfElementsToBeMoreThan(By by, int number) {
        log.info("Waiting for number of elements to be more than: " + number + " for locator: " + by);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(by, number));
    }

    public void waitForNumberOfElementsToBeLessThan(By by, int number) {
        log.info("Waiting for number of elements to be less than: " + number + " for locator: " + by);
        wait.until(ExpectedConditions.numberOfElementsToBeLessThan(by, number));
    }

    // --- Actions ---

    public void waitForElementToBePresent(By by) {
        log.info("Waiting for element to be present: " + by);
        wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    public void waitForElementToBeStale(WebElement element) {
        log.info("Waiting for element to be stale: " + element);
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    public void moveToElement(By by) {
        log.info("Moving to element: " + by);
        WebElement element = findElement(by);
        actions.moveToElement(element).perform();
    }

    public void dragAndDrop(By source, By target) {
        log.info("Dragging and dropping from: " + source + " to: " + target);
        WebElement sourceElement = findElement(source);
        WebElement targetElement = findElement(target);
        actions.dragAndDrop(sourceElement, targetElement).perform();
    }

    public void doubleClick(By by) {
        log.info("Double-clicking on element: " + by);
        WebElement element = findElement(by);
        actions.doubleClick(element).perform();
    }

    public void contextClick(By by) {
        log.info("Right-clicking on element: " + by);
        WebElement element = findElement(by);
        actions.contextClick(element).perform();
    }

    public void clickAndHold(By by) {
        log.info("Clicking and holding on element: " + by);
        WebElement element = findElement(by);
        actions.clickAndHold(element).perform();
    }

    public void release(By by) {
        log.info("Releasing on element: " + by);
        WebElement element = findElement(by);
        actions.release(element).perform();
    }

    // --- Select ---

    public void sendKeysToElement(By by, String text) {
        log.info("Sending keys: " + text + " to element: " + by);
        WebElement element = findElement(by);
        actions.sendKeys(element, text).perform();
    }

    public void hoverOverElement(By by) {
        log.info("Hovering over element: " + by);
        WebElement element = findElement(by);
        actions.moveToElement(element).perform();
    }

    public void selectByVisibleText(By by, String text) {
        log.info("Selecting by visible text: " + text + " from element: " + by);
        Select select = new Select(findElement(by));
        select.selectByVisibleText(text);
    }

    public void selectByValue(By by, String value) {
        log.info("Selecting by value: " + value + " from element: " + by);
        Select select = new Select(findElement(by));
        select.selectByValue(value);
    }

    public void selectByIndex(By by, int index) {
        log.info("Selecting by index: " + index + " from element: " + by);
        Select select = new Select(findElement(by));
        select.selectByIndex(index);
    }

    // --- Window Handling ---

    public List<String> getAllSelectedOptions(By by) {
        log.info("Getting all selected options from element: " + by);
        Select select = new Select(findElement(by));
        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        List<String> selectedTexts = new ArrayList<>();
        for (WebElement option : selectedOptions) {
            selectedTexts.add(option.getText());
        }
        return selectedTexts;
    }

    public String getFirstSelectedOption(By by) {
        log.info("Getting first selected option from element: " + by);
        Select select = new Select(findElement(by));
        return select.getFirstSelectedOption().getText();
    }

    public void switchToWindow(String windowHandle) {
        log.info("Switching to window: " + windowHandle);
        WebDrv.getInstance().getWebDriver().switchTo().window(windowHandle);
    }

    public void switchToDefaultContent() {
        log.info("Switching to default content");
        WebDrv.getInstance().getWebDriver().switchTo().defaultContent();
    }

    // --- Frame Handling ---

    public String getWindowHandle() {
        log.info("Getting current window handle");
        return WebDrv.getInstance().getWebDriver().getWindowHandle();
    }

    public Set<String> getWindowHandles() {
        log.info("Getting all window handles");
        return WebDrv.getInstance().getWebDriver().getWindowHandles();
    }

    public void switchToFrame(int index) {
        log.info("Switching to frame with index: " + index);
        WebDrv.getInstance().getWebDriver().switchTo().frame(index);
    }

    // --- JavaScript Executor ---

    public void switchToFrame(String nameOrId) {
        log.info("Switching to frame with name or ID: " + nameOrId);
        WebDrv.getInstance().getWebDriver().switchTo().frame(nameOrId);
    }

    public void switchToFrame(WebElement frameElement) {
        log.info("Switching to frame with element: " + frameElement);
        WebDrv.getInstance().getWebDriver().switchTo().frame(frameElement);
    }

    public void executeJavaScript(String script, Object... args) {
        log.info("Executing JavaScript: " + script);
        JavascriptExecutor js = (JavascriptExecutor) WebDrv.getInstance().getWebDriver();
        js.executeScript(script, args);
    }

    public Object executeJavaScriptWithReturn(String script, Object... args) {
        log.info("Executing JavaScript with return: " + script);
        JavascriptExecutor js = (JavascriptExecutor) WebDrv.getInstance().getWebDriver();
        return js.executeScript(script, args);
    }

    public void scrollToElement(By by) {
        log.info("Scrolling to element: " + by);
        WebElement element = findElement(by);
        executeJavaScript("arguments[0].scrollIntoView(true);", element);
    }

    // --- Custom Waits ---

    public void scrollToBottom() {
        log.info("Scrolling to bottom of page");
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    // --- Alerts ---

    public void scrollToTop() {
        log.info("Scrolling to top of page");
        executeJavaScript("window.scrollTo(0, 0)");
    }

    public void acceptAlert() {
        log.info("Accepting alert");
        Alert alert = WebDrv.getInstance().getWebDriver().switchTo().alert();
        alert.accept();
    }

    public void dismissAlert() {
        log.info("Dismissing alert");
        Alert alert = WebDrv.getInstance().getWebDriver().switchTo().alert();
        alert.dismiss();
    }

    public String getAlertText() {
        log.info("Getting alert text");
        Alert alert = WebDrv.getInstance().getWebDriver().switchTo().alert();
        return alert.getText();
    }

    public void sendKeysToAlert(String text) {
        log.info("Sending keys to alert: " + text);
        Alert alert = WebDrv.getInstance().getWebDriver().switchTo().alert();
        alert.sendKeys(text);
    }

    // --- Upload ---
    public void uploadFile(By by, String filePath) {
        log.info("Uploading file: " + filePath + " to element: " + by);
        File file = new File(filePath);
        if (file.exists()) {
            findElement(by).sendKeys(file.getAbsolutePath());
        } else {
            log.error("File not found: " + filePath);
            throw new RuntimeException("File not found: " + filePath);
        }
    }

    public void navigateToRelativeUrl(String relativeUrl) {
        log.info("Navigating to relative URL: " + relativeUrl);
        String baseUrl = getCurrentUrl(); // Or get it from a config file
        WebDrv.getInstance().getWebDriver().get(baseUrl + relativeUrl);
    }

    public String getPageSource() {
        log.info("Getting page source");
        return WebDrv.getInstance().getWebDriver().getPageSource();
    }

    public void submit(By by) {
        log.info("Submitting form: " + by);
        findElement(by).submit();
    }

    public void highlightElement(By by) {
        log.info("Highlighting element: " + by);
        WebElement element = findElement(by);
        executeJavaScript("arguments[0].style.border='3px solid red'", element);
    }

    public void removeHighlight(By by) {
        log.info("Removing highlight from element: " + by);
        WebElement element = findElement(by);
        executeJavaScript("arguments[0].style.border=''", element);
    }

    public void uploadMultipleFiles(By by, String... filePaths) {
        log.info("Uploading multiple files to element: " + by);
        for (String filePath : filePaths) {
            uploadFile(by, filePath);
        }
    }

    public boolean isFramePresent(By by) {
        log.info("Checking if frame is present: " + by);
        try {
            WebDrv.getInstance().getWebDriver().switchTo().frame(findElement(by));
            WebDrv.getInstance().getWebDriver().switchTo().defaultContent();
            return true;
        } catch (NoSuchFrameException e) {
            log.error("Frame not present: " + by, e);
            return false;
        }
    }

    public void waitForElementAttributeToContain(By by, String attribute, String value) {
        log.info("Waiting for element attribute to contain: " + value + " for locator: " + by);
        wait.until(ExpectedConditions.attributeContains(by, attribute, value));
    }

    public void moveToElementWithOffset(By by, int xOffset, int yOffset) {
        log.info("Moving to element with offset: " + by + " xOffset: " + xOffset + " yOffset: " + yOffset);
        WebElement element = findElement(by);
        actions.moveToElement(element, xOffset, yOffset).perform();
    }

    public void dragAndDropByOffset(By by, int xOffset, int yOffset) {
        log.info("Dragging and dropping by offset: " + by + " xOffset: " + xOffset + " yOffset: " + yOffset);
        WebElement element = findElement(by);
        actions.dragAndDropBy(element, xOffset, yOffset).perform();
    }

    public void clickAndHoldWithOffset(By by, int xOffset, int yOffset) {
        log.info("Clicking and holding with offset: " + by + " xOffset: " + xOffset + " yOffset: " + yOffset);
        WebElement element = findElement(by);
        actions.clickAndHold(element).moveByOffset(xOffset, yOffset).perform();
    }

    public void releaseWithOffset(By by, int xOffset, int yOffset) {
        log.info("Releasing with offset: " + by + " xOffset: " + xOffset + " yOffset: " + yOffset);
        WebElement element = findElement(by);
        actions.release(element).perform();
    }

    public void performAction(Action action) {
        log.info("Performing custom action");
        action.perform();
    }

    public void moveToElementAndClick(By by) {
        log.info("Moving to element and clicking: " + by);
        WebElement element = findElement(by);
        actions.moveToElement(element).click().perform();
    }

    public void moveToElementAndDoubleClick(By by) {
        log.info("Moving to element and double-clicking: " + by);
        WebElement element = findElement(by);
        actions.moveToElement(element).doubleClick().perform();
    }

    public String getCurrentUrl() {
        log.info("Getting current URL");
        return WebDrv.getInstance().getWebDriver().getCurrentUrl();
    }

    public String getPageTitle() {
        log.info("Getting page title");
        return WebDrv.getInstance().getWebDriver().getTitle();
    }

    public void refreshPage() {
        log.info("Refreshing the page");
        WebDrv.getInstance().getWebDriver().navigate().refresh();
    }

    public void goBack() {
        log.info("Navigating back");
        WebDrv.getInstance().getWebDriver().navigate().back();
    }

    public void goForward() {
        log.info("Navigating forward");
        WebDrv.getInstance().getWebDriver().navigate().forward();
    }

    public String getDomainName() {
        log.info("Getting domain name");
        String currentUrl = getCurrentUrl();
        try {
            java.net.URL url = new java.net.URL(currentUrl);
            return url.getHost();
        } catch (java.net.MalformedURLException e) {
            log.error("Malformed URL: " + currentUrl, e);
            return null;
        }
    }

    public String getProtocol() {
        log.info("Getting protocol");
        String currentUrl = getCurrentUrl();
        try {
            java.net.URL url = new java.net.URL(currentUrl);
            return url.getProtocol();
        } catch (java.net.MalformedURLException e) {
            log.error("Malformed URL: " + currentUrl, e);
            return null;
        }
    }

    public String getTagName(By by) {
        log.info("Getting tag name of element: " + by);
        return findElement(by).getTagName();
    }

    public Dimension getSize(By by) {
        log.info("Getting size of element: " + by);
        return findElement(by).getSize();
    }

    public Point getLocation(By by) {
        log.info("Getting location of element: " + by);
        return findElement(by).getLocation();
    }

    public Rectangle getRect(By by) {
        log.info("Getting rectangle of element: " + by);
        return findElement(by).getRect();
    }

    public boolean isElementPresent(By by) {
        log.info("Checking if element is present: " + by);
        try {
            WebDrv.getInstance().getWebDriver().findElement(by);
            return true;
        } catch (NoSuchElementException e) {
            log.error("Element not present: " + by, e);
            return false;
        }
    }

    public boolean isElementVisible(By by) {
        log.info("Checking if element is visible: " + by);
        try {
            return WebDrv.getInstance().getWebDriver().findElement(by).isDisplayed();
        } catch (NoSuchElementException e) {
            log.error("Element not visible: " + by, e);
            return false;
        }
    }

    public boolean isElementClickable(By by) {
        log.info("Checking if element is clickable: " + by);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
            return true;
        } catch (TimeoutException e) {
            log.error("Element not clickable: " + by, e);
            return false;
        }
    }

    public String getPlaceholder(By by) {
        log.info("Getting placeholder of element: " + by);
        return getAttribute(by, "placeholder");
    }

    public void clickElementWithJS(By by) {
        log.info("Clicking element with JS: " + by);
        WebElement element = findElement(by);
        executeJavaScript("arguments[0].click();", element);
    }

    public void sendKeysWithJS(By by, String text) {
        log.info("Sending keys with JS: " + text + " to element: " + by);
        WebElement element = findElement(by);
        executeJavaScript("arguments[0].value='" + text + "';", element);
    }

    public boolean isAlertPresent() {
        log.info("Checking if alert is present");
        try {
            WebDrv.getInstance().getWebDriver().switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            log.error("No alert present", e);
            return false;
        }
    }

    public List<Cookie> getCookies() {
        log.info("Getting all cookies");
        return new ArrayList<>(WebDrv.getInstance().getWebDriver().manage().getCookies());
    }

    public Cookie getCookieNamed(String name) {
        log.info("Getting cookie named: " + name);
        return WebDrv.getInstance().getWebDriver().manage().getCookieNamed(name);
    }

    public void addCookie(Cookie cookie) {
        log.info("Adding cookie: " + cookie.getName());
        WebDrv.getInstance().getWebDriver().manage().addCookie(cookie);
    }

    public void deleteCookieNamed(String name) {
        log.info("Deleting cookie named: " + name);
        WebDrv.getInstance().getWebDriver().manage().deleteCookieNamed(name);
    }

    public void deleteAllCookies() {
        log.info("Deleting all cookies");
        WebDrv.getInstance().getWebDriver().manage().deleteAllCookies();
    }

    public void takeScreenshot(String fileName) {
        log.info("Taking screenshot: " + fileName);
        try {
            File screenshot = ((TakesScreenshot) WebDrv.getInstance().getWebDriver()).getScreenshotAs(OutputType.FILE);
            // You'll need to implement the logic to save the screenshot to a file
            FileUtils.copyFile(screenshot, new File("screenshots/" + fileName + ".png"));
        } catch (Exception e) {
            log.error("Error taking screenshot: " + fileName, e);
        }
    }

    public List<LogEntry> getBrowserLogs() {
        log.info("Getting browser logs");
        return WebDrv.getInstance().getWebDriver().manage().logs().get(LogType.BROWSER).getAll();
    }

    public List<LogEntry> getNetworkLogs() {
        log.info("Getting network logs");
        return WebDrv.getInstance().getWebDriver().manage().logs().get(LogType.PERFORMANCE).getAll();
    }

    public String getText(WebElement element) {
        log.info("Getting text from element: " + element.getText());
        return element.getText();
    }

    public boolean isDisplayed(WebElement element) {
        log.info("Checking if element is displayed: " + element.getText());

        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            log.error("Element not displayed: " + element, e);
            return false;
        }
    }

    public void waitForElementToBeClickable(WebElement element) {
        log.info("Waiting for element to be clickable: " + element);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementToBeInvisible(WebElement element) {
        log.info("Waiting for element to be invisible: " + element);
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForTextToBePresentInElement(WebElement element, String text) {
        log.info("Waiting for text: " + text + " to be present in element: " + element);
        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public void moveToElement(WebElement element) {
        log.info("Moving to element: " + element);
        actions.moveToElement(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        log.info("Dragging and dropping from: " + source + " to: " + target);
        actions.dragAndDrop(source, target).perform();
    }

    public void doubleClick(WebElement element) {
        log.info("Double-clicking on element: " + element);
        actions.doubleClick(element).perform();
    }

    public void contextClick(WebElement element) {
        log.info("Right-clicking on element: " + element);
        actions.contextClick(element).perform();
    }

    public void clickAndHold(WebElement element) {
        log.info("Clicking and holding on element: " + element);
        actions.clickAndHold(element).perform();
    }

    public void release(WebElement element) {
        log.info("Releasing on element...");
        actions.release(element).perform();
    }

    public void sendKeysToElement(WebElement element, String text) {
        log.info("Sending keys:: " + text);
        actions.sendKeys(element, text).perform();
    }

    public void selectByVisibleText(WebElement element, String text) {
        log.info("Selecting by visible text: " + text + " from element: " + element.getText());
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        log.info("Selecting by value: " + value + " from element: " + element);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        log.info("Selecting by index: " + index + " from element: " + element);
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    public List<String> getAllSelectedOptions(WebElement element) {
        log.info("Getting all selected options from element: " + element);
        Select select = new Select(element);
        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        List<String> selectedTexts = new ArrayList<>();
        for (WebElement option : selectedOptions) {
            selectedTexts.add(option.getText());
        }
        return selectedTexts;
    }

    public String getFirstSelectedOption(WebElement element) {
        log.info("Getting first selected option from element: " + element);
        Select select = new Select(element);
        return select.getFirstSelectedOption().getText();
    }

    public void clickElementWithJS(WebElement element) {
        log.info("Clicking element with JS: " + element);
        executeJavaScript("arguments[0].click();", element);
    }

    public void sendKeysWithJS(WebElement element, String text) {
        log.info("Sending keys with JS: " + text + " to element: " + element);
        executeJavaScript("arguments[0].value='" + text + "';", element);
    }

    public void scrollToElement(WebElement element) {
        log.info("Scrolling to element: " + element);
        executeJavaScript("arguments[0].scrollIntoView(true);", element);
    }

    public void highlightElement(WebElement element) {
        log.info("Highlighting element: " + element);
        executeJavaScript("arguments[0].style.border='3px solid red'", element);
    }

    public void removeHighlight(WebElement element) {
        log.info("Removing highlight from element: " + element);
        executeJavaScript("arguments[0].style.border=''", element);
    }

    public void uploadTheFile(WebElement element, String filePath) {
        log.info("Uploading file: " + filePath + " to element: " + element);
        File file = new File(filePath);
        if (file.exists()) {
            element.sendKeys(file.getAbsolutePath());
        } else {
            log.error("File not found: " + filePath);
            throw new RuntimeException("File not found: " + filePath);
        }
    }

    public void uploadMultipleFiles(WebElement element, String... filePaths) {
        log.info("Uploading multiple files to element: " + element);
        for (String filePath : filePaths) {
            uploadFile(element, filePath);
        }
    }

    public void waitForElementAttributeToContain(WebElement element, String attribute, String value) {
        log.info("Waiting for element attribute to contain: " + value + " for element: " + element);
        wait.until(ExpectedConditions.attributeContains(element, attribute, value));
    }

    public void waitForAllElementsToBeVisible(List<WebElement> elements) {
        log.info("Waiting for all elements to be visible: " + elements);
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public void waitForAllElementsToBeClickable(List<WebElement> elements) {
        log.info("Waiting for all elements to be clickable: " + elements.stream().map(WebElement::getText).toList());
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public void waitForAllElementsToBeInvisible(List<WebElement> elements) {
        log.info("Waiting for all elements to be invisible: " + elements);
        wait.until(ExpectedConditions.invisibilityOfAllElements(elements));
    }

    public void waitForAllElementsTextToBePresent(List<WebElement> elements, String text) {
        log.info("Waiting for all elements to contain text: " + text + " for elements: " + elements);
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.textToBePresentInElement(element, text));
        }
    }

    public void waitForAllElementsAttributeToContain(List<WebElement> elements, String attribute, String value) {
        log.info("Waiting for all elements to contain attribute: " + attribute + " with value: " + value + " for elements: " + elements);
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.attributeContains(element, attribute, value));
        }
    }

    public void waitForAnyElementToBeVisible(List<WebElement> elements) {
        log.info("Waiting for any element to be visible: " + elements);
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public void waitForAnyElementToBeClickable(List<WebElement> elements) {
        log.info("Waiting for any element to be clickable");
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public void waitForAnyElementToBeInvisible(List<WebElement> elements) {
        log.info("Waiting for any element to be invisible: " + elements);
        wait.until(ExpectedConditions.invisibilityOfAllElements(elements));
    }

    public void waitForAnyElementAttributeToContain(List<WebElement> elements, String attribute, String value) {
        log.info("Waiting for any element to contain attribute: " + attribute + " with value: " + value + " for elements: " + elements);
        wait.until(ExpectedConditions.or(elements.stream().map(element -> ExpectedConditions.attributeContains(element, attribute, value)).toArray(ExpectedCondition[]::new)));
    }

    public List<String> getElementsText(List<WebElement> elements) {
        log.info("Getting text of all elements: " + elements);
        List<String> texts = new ArrayList<>();
        for (WebElement element : elements) {
            texts.add(element.getText());
        }
        return texts;
    }

    public List<String> getElementsAttribute(List<WebElement> elements, String attributeName) {
        log.info("Getting attribute: " + attributeName + " of all elements: " + elements);
        List<String> attributes = new ArrayList<>();
        for (WebElement element : elements) {
            attributes.add(element.getDomAttribute(attributeName));
        }
        return attributes;
    }

    public List<String> getElementsCssValue(List<WebElement> elements, String cssValue) {
        log.info("Getting css value: " + cssValue + " of all elements: " + elements);
        List<String> cssValues = new ArrayList<>();
        for (WebElement element : elements) {
            cssValues.add(element.getCssValue(cssValue));
        }
        return cssValues;
    }

    public void clickAllElements(List<WebElement> elements) {
        log.info("Clicking all elements: " + elements);
        for (WebElement element : elements) {
            click(element);
        }
    }

    public boolean isAllElementsDisplayed(List<WebElement> elements) {
        log.info("Checking if all elements are displayed: " + elements);
        for (WebElement element : elements) {
            if (!isDisplayed(element)) {
                return false;
            }
        }
        return true;
    }

    public void clickOnBrowserBackButton() {
        WebDrv.getInstance().getWebDriver().navigate().back();

    }

    public void assertManageCookiesPage() throws Exception {
        NavigateToNewTab.navigateToNewTab();
    }

    private List<String> getIdListOfExpectedChildElements(List<String> elementIds) {
        List<String> ids = new ArrayList<>();
        ids.addAll(elementIds);
        ids.remove(0);
        return ids;
    }

    public void assertOnOrderOfWebElementsByListOrder(List<String> elementIds) {
        String idOfParentElement = elementIds.get(0);
        WebElement parentWebElement = WebDrv.getInstance().getWebDriver().findElement(By.id(idOfParentElement));
        List<WebElement> childWebElements = parentWebElement.findElements(By.xpath(".//*"));
        WebElementOrderChecker webElementOrderChecker = new WebElementOrderCheckerImpl(childWebElements);
        List<String> childIds = getIdListOfExpectedChildElements(elementIds);
        Assert.assertTrue(webElementOrderChecker.areWebElementsOrderedLikeSpecifiedListByElementId(getIdListOfExpectedChildElements(childIds)), "Web Elements are expected to be in the order: " + childIds);
    }

    public void assertOnSubHeadingText(String subHeading) {
        WebElement ele = WebDrv.getInstance().getWebDriver().findElement(By.linkText(subHeading));
        Assert.assertEquals(subHeading, ele.getText());
    }


    public CheckoutOverviewPage clickOnContinueButton() {
        checkoutYourInformationPage.clickOnContinueButton();
        return new CheckoutOverviewPage();
    }

    public void clickCancelButton() {
        WebElement ele = WebDrv.getInstance().getWebDriver().findElement(By.xpath("//a[normalize-space()='CANCEL']"));
        ele.click();
    }
}
