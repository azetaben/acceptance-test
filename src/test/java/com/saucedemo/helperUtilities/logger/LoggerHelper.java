package com.saucedemo.helperUtilities.logger;

import com.saucedemo.utils.PathUtil;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class LoggerHelper {

    private static boolean root = false;

    public static Logger getLogger(Class cls) {
        if (root) {
            return Logger.getLogger(cls);
        }
        PropertyConfigurator.configure(PathUtil.getLog4jPropertiesPath());
        root = true;
        return Logger.getLogger(cls);
    }


}
