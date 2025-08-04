/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.global;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Properties;
import java.util.ResourceBundle;

/**
 *
 * @author Eduardo IT
 */
public class EnvironmentVariable {
     
    public static final String C_PROPERTY_PROJECT_PATH = "PROPERTY_PROJECT_PATH";
    
    static Properties properties;
    
     static {
         
         AccessController.doPrivileged(new PrivilegedAction() {
             
            @Override
             public Object run() {
                 
                  properties = new Properties();
                  
                  ResourceBundle resourceBundle = ResourceBundle.getBundle("com/gacelaenvironment/logging/message/message");
                  
                  properties.put("loggingMessage", resourceBundle);                 
                 return null;
             }
         });
         

     }    
    
    private EnvironmentVariable() {
       
    }
    
    public static EnvironmentVariable instance() {
        return EnvironmentVariableHolder.INSTANCE;
    }
    
    private static class EnvironmentVariableHolder {

        private static final EnvironmentVariable INSTANCE = new EnvironmentVariable();
    }
    
    
    public void setCurrentProjectFolder(String projectFolder){
        removeProperty(C_PROPERTY_PROJECT_PATH);
        addProperty(C_PROPERTY_PROJECT_PATH, projectFolder);
    
    }
    
    public boolean exists(String key){
        return properties.contains(key);
    }
    
    public void addProperty(String key, Object value){
        properties.put(key, value);
    }
    
    public void removeProperty(String key){
        properties.remove(key);
    }
    
    public void updateProperty(String key, Object value){
        removeProperty(key);
        addProperty(key, value);
    }
    
    public Object getProperty(String key){
        return properties.get(key);
    }
}
