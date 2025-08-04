/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;

/**
 *
 * @author Eduardo IT
 */
public class PropertyFileUtil {

    public static Properties getProperty(String url){
        try {
            Properties properties;
            try (FileInputStream isFile = new FileInputStream(url)) {
                properties = new Properties();
                properties.load(isFile);
            }
            return properties;
             

        } catch (IOException ex) { 
        }
        return null;
    }

    public static void setProperty(String key, String value, String url) {
        try {

            Properties properties = getProperty(url);
            if (properties != null) {
                try (FileOutputStream fos = new FileOutputStream(url)) {
                    properties.setProperty(key, value);
                    properties.store(fos, null);
                }
            }
        } catch (IOException ex) {
        }
    }
    
        public static void setProperty(Map<String,String> mProp, String url) {
        try {

            Properties properties = getProperty(url);
            if (properties != null) {
                try (FileOutputStream fos = new FileOutputStream(url)) {
                    
                    for (Map.Entry<String, String> entry : mProp.entrySet()) 
                         properties.setProperty(entry.getKey(), entry.getValue()); 
                     
                    properties.store(fos, null);
                }
            }
        } catch (IOException ex) {
        }
    }

    public static void setProperty(Properties properties, String url) {
        try {
 
            if (properties != null) {
                try (FileOutputStream fos = new FileOutputStream(url)) {
                       
                    properties.store(fos, null);
                }
            }
        } catch (IOException ex) {
        }
    }        
    public static String getValue(String key, String url) throws IOException {
        Properties properties = getProperty(url);
        return properties.getProperty(key);
    }
}
