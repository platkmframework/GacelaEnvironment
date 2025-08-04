/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.io.File;
import java.io.IOException; 
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 *
 * @author Eduardo IT
 */
public class ClassConfigurationFileManager {
    
    
   Properties properties;
    List<String> listAlreadyLoaded;
    
    private ClassConfigurationFileManager() {
        
        properties = new Properties();
        listAlreadyLoaded = new ArrayList<String>();
        
    }
    
    public static ClassConfigurationFileManager getInstance() {
        return ClassConfigurationFileManagerHolder.INSTANCE;
    }
    
    public String getProperty(String key){
        return properties.getProperty(key);
    }
    
    public void loadPropertiesFile(String fileName) {
        
        if(!listAlreadyLoaded.contains(fileName)){
            
            listAlreadyLoaded.add(fileName);
            
            try {

                InputStream inputStream = ResourceManager.getResourceAsStream(fileName);

                properties.load(inputStream); 

            } catch (IOException ex) {
                //Logger.getLogger(RegisterFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }
                
           
            
        }
    }    
    
    
    private static class ClassConfigurationFileManagerHolder {

        private static final ClassConfigurationFileManager INSTANCE = new ClassConfigurationFileManager();
    }
}
