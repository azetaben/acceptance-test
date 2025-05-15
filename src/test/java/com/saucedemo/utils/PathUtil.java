package com.saucedemo.utils;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class PathUtil {

    private PathUtil() {
    }

    public static String getProjectRootDir() {
        return System.getProperty("user.dir");
    }

    public static String getAbsolutePath(String... relativePathSegments) {
        Path path = Paths.get(getProjectRootDir(), relativePathSegments);
        return path.normalize().toString();
    }

    public static String getCucumberOptionsFeatureFilePath() {
        return getAbsolutePath("src", "test", "java", "com", "saucedemo", "cucumber", "features");
    }

    public static String getConfigPropertiesPath() {
        return getAbsolutePath("src", "test", "resources", "config", "config.properties");
    }

    public static String getLog4jPropertiesPath() {
        return getAbsolutePath("src", "test", "resources", "config", "log4j.properties");
    }

    public static String getBrowserDriverExecutablePath() {
        return getAbsolutePath("src", "test", "resources", "drivers");
    }

    public static String getChromeDriverExecutablePath() {
        return getAbsolutePath("src", "test", "resources", "drivers");
    }

    public static String getFirefoxDriverExecutablePath() {
        return getAbsolutePath("src", "test", "resources", "drivers");
    }

    public static String getEdgeDriverExecutablePath() {
        return getAbsolutePath("src", "test", "resources", "drivers");
    }

    public static String getTestDataDir() {
        return getAbsolutePath("src", "test", "resources", "testdata");
    }

    public static String getTestDataFilePath(String fileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", fileName);
    }

    public static String getTestDataCsvFilePath(String csvFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "csvFiles", csvFileName);
    }

    public static String getTestDataXmlFilePath(String xmlFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "xmlFiles", xmlFileName);
    }

    public static String getTestDataYamlFilePath(String yamlFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "yamlFiles", yamlFileName);
    }

    public static String getPerformanceScorePath(String jsonFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "jsonFiles", jsonFileName);
    }

    public static String getTestDataExcelFilePath(String excelFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "excelFiles", excelFileName);
    }

    public static String getTestDataJsonFilePath(String jsonFileName) {
        return getAbsolutePath("src", "test", "resources", "testdata", "jsonFiles", jsonFileName);
    }

    public static String getScreenshotsDir() {
        // new File(screenshotsPath).mkdirs();
        return getAbsolutePath("target", "screenshots");
    }

    public static String getScreenshotsDirFileName(String screenShotName) {
        // new File(screenshotsPath).mkdirs();
        return getAbsolutePath("screenShots", screenShotName);
    }


    public static String getReportsDir() {
        // new File(reportsPath).mkdirs();
        return getAbsolutePath("target", "reports");
    }

    public static String getExcelFilePath(String s) {
        return getAbsolutePath("src", "test", "resources", "testdata", s);
    }


    public static void main(String[] args) {
        // Example usage (for testing the PathHelper itself)
        System.out.println("Project Root: " + getProjectRootDir());
        System.out.println("Config Properties Path: " + getConfigPropertiesPath());
        System.out.println("Test Data Directory: " + getTestDataDir());
        System.out.println("Test Data File (example.xlsx): " + getTestDataExcelFilePath("testData.xlsx"));
        System.out.println("Test Data File (userTestData.java): " + getTestDataFilePath("userTestData.java"));
        System.out.println("Screenshots Directory: " + getScreenshotsDir());
        System.out.println("Reports Directory: " + getReportsDir());
        System.out.println("Json Data File: " + getTestDataJsonFilePath("testData.json"));
    }

}