/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
package com.gacelaenvironment.architecturepackage.desktop.editor.handler;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public class IDEcutomPropertiesManager {
 
    
     public static final String C_CURRENT_IDE_PATH = "currentIDEPath";
     public static final String C_CURRENT_PROJECT_PATH = "currentProjectPath";
     
    Map<String,String> mapCustomProperties;
    
    private IDEcutomPropertiesManager() {
        mapCustomProperties = new HashMap<>();
        loadDefault();
    }
    
    public static IDEcutomPropertiesManager getInstance() {
        return CutomPropertiesManagerHolder.INSTANCE;
    }

    private void loadDefault() {
        mapCustomProperties.put(C_CURRENT_IDE_PATH, (new File("")).getAbsolutePath());
    }
    
    public void addCustomProperty(String key, String value){
        mapCustomProperties.put(key, value);
    }
    
    public void addCurrentProjectPath(String currentProjectPath){
        
        mapCustomProperties.put(C_CURRENT_PROJECT_PATH, currentProjectPath);
    }

    public Map<String, String> getMapCustomProperties() {
        return mapCustomProperties;
    }
    
    
    private static class CutomPropertiesManagerHolder {

        private static final IDEcutomPropertiesManager INSTANCE = new IDEcutomPropertiesManager();
    }
    
    
    
    
}
