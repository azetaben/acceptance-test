package com.saucedemo.webdriverutilities;

import com.saucedemo.utils.PathUtil;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UserWebDriver {
    private static final Logger log = LogManager.getLogger(UserWebDriver.class);
    private static UserWebDriver instance = null;
    private WebDriver webDriver;

    private UserWebDriver() {
    }

    public static UserWebDriver getInstance() {
        if (instance == null) {
            instance = new UserWebDriver();
        }
        return instance;
    }

    public static void getScreenshot(WebElement element) throws IOException {
        File srcScreenShot = element.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(srcScreenShot, new File(PathUtil.getScreenshotsDirFileName("screenShot.png")));
        log.info("Screenshot saved: " + PathUtil.getScreenshotsDirFileName("screenShot.png"));
    }

    public static String takeElementScreenshot(WebElement element, String fileNamePrefix) throws IOException {
        File srcScreenShot = element.getScreenshotAs(OutputType.FILE);
        String screenshotsDirectory = PathUtil.getScreenshotsDir();
        Path screenshotDirPath = Paths.get(screenshotsDirectory);
        if (!Files.exists(screenshotDirPath)) {
            Files.createDirectories(screenshotDirPath);
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
        String screenshotFileName = fileNamePrefix + "_" + timestamp + ".png";
        File destFile = new File(screenshotDirPath.resolve(screenshotFileName).toString());

        FileHandler.copy(srcScreenShot, destFile);
        System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        return destFile.getAbsolutePath();
    }

    public WebDriver openBrowser(String url, DesiredCapabilities caps) throws MalformedURLException {
        webDriver = WebDriverConfig
                .configureAndOpenBrowser(url, caps,
                        webDriver);
        return webDriver;
    }

    public WebDriver getWebDriver() {
        return webDriver;

    }

}
