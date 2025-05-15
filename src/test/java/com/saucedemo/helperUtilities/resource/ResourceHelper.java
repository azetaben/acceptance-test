package com.saucedemo.helperUtilities.resource;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class ResourceHelper {
    private static final Logger log = LogManager.getLogger(ResourceHelper.class);

    public static String getResourcePath(String path) {
        String basePath = System.getProperty("user.dir");
        return basePath + "/" + path;
    }

    public static String getBaseResourcePath() {
        return com.saucedemo.helperUtilities.resource.ResourceHelper.class.getClass().getResource("/").getPath();
    }

    public static InputStream getResourcePathInputStream(String resource) throws FileNotFoundException {
        return new FileInputStream(com.saucedemo.helperUtilities.resource.ResourceHelper.getResourcePath(resource));
    }
}
