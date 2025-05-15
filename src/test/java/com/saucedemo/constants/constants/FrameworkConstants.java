package com.saucedemo.constants.constants;

public final class FrameworkConstants {

    private static final int IMPLICITWAIT = 10;
    private static final int EXPLICITWAIT = 15;
    private static final String RESOURCESPATH = System.getProperty("user.dir") + "/src/testScripts/resources";
    private static final String CONFIG_PROPERTIES_DIRECTORY = "properties\\config.properties";
    private static final String JSONPATH = System.getProperty("user.dir") + "//src//testScripts//java//resources//testData//jsonFiles//Register.json";
    private static final String EXCEL_FILE_PATH = System.getProperty("user.dir") + "//src//testScripts//java//resources//testData//excelFiles//testData.xlsx";
    private static final String EXCELPATH = RESOURCESPATH + "//testData//excelFiles//testData.xlsx";
    private static final String CHROMEDRIVERPATH = RESOURCESPATH + "/executables/chromedriver.exe";
    private static final String GECKODRIVERPATH = RESOURCESPATH + "/executables/geckodriver.exe";
    private static final String CONFIGFILEPATH = RESOURCESPATH + "/config/configfile/config.properties";
    private static final String JSONCONFIGFILEPATH = RESOURCESPATH + "//testData//jsonFiles//Register.json";
    private static final String RUNMANGERSHEET = "RUNMANAGER";
    private static final String ITERATIONDATASHEET = "DATA";
    private static final String EXTENTREPORTFOLDERPATH = System.getProperty("user.dir") + "/extent-testScripts-output/";
    private static String extentReportFilePath = "";

    private FrameworkConstants() {
    }

    public static String getConfigPropertiesDirectory() {
        return CONFIG_PROPERTIES_DIRECTORY;
    }

    public static String getJsonpath() {
        return JSONPATH;
    }

    public static int getImplicitwait() {
        return IMPLICITWAIT;
    }

    public static int getExplicitwait() {
        return EXPLICITWAIT;
    }

    public static String getExcelFilePath() {
        return EXCEL_FILE_PATH;
    }

    public static String getGeckoDriverPath() {
        return GECKODRIVERPATH;
    }

    public static String getJsonconfigfilepath() {
        return JSONCONFIGFILEPATH;
    }

    public static String getRunManagerDatasheet() {
        return RUNMANGERSHEET;
    }

    public static String getIterationDatasheet() {
        return ITERATIONDATASHEET;
    }

    public static String getConfigFilePath() {
        return CONFIGFILEPATH;
    }

    public static String getChromeDriverPath() {
        return CHROMEDRIVERPATH;
    }
}
