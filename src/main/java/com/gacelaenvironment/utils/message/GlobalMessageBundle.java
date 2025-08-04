/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.message;
 
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

/**
 *
 * @author Eduardo IT
 */
public class GlobalMessageBundle {
    
    private Map<String,ResourceBundle> listMessageGlobalBundle;
    
    private GlobalMessageBundle() {
        listMessageGlobalBundle = new HashMap<String, ResourceBundle>();
    }
    
    public static GlobalMessageBundle instance() {
        return GlobalMessageBundleHolder.INSTANCE;
    }

    public String msg(Class pClass, String label) {
        String resourcesPathName=pClass.getName().replace(".", "/");
        int indice = resourcesPathName.lastIndexOf("/");
        resourcesPathName = resourcesPathName.substring(0, indice) + "/resources/" + getSimpleClassName(pClass) ;
        return ResourceBundle.getBundle(resourcesPathName).getString(label);
    }

    private String getSimpleClassName(Class pClass) {
        String className = pClass.getName().substring(pClass.getName().lastIndexOf(".") +1);
        
        if(className.indexOf("$")>-1){
            className = className.substring(0,className.indexOf("$"));
        }
        
        return className;
        
    }
    
    private static class GlobalMessageBundleHolder {

        private static final GlobalMessageBundle INSTANCE = new GlobalMessageBundle();
    }
    
    public void init(String key, String msgProperpiesFilePath){
    
        if(!listMessageGlobalBundle.containsKey(key)){
            listMessageGlobalBundle.put(key, ResourceBundle.getBundle(msgProperpiesFilePath));
        }
    }

    public ResourceBundle getMessageGlobalBundle(String key) {
        return listMessageGlobalBundle.get(key);
    }
    
    public String msg(String key, String label) {
        return listMessageGlobalBundle.get(key).getString(label);
    }    
    
    
    
}
