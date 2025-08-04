/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.utils.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * Se guardan las configuraciones en la carpeta de home del usuario
 * @author Eduardo IT
 */
public class RegisterFileManager {
  
    private List<String> filesRegistered;
    private Map<String, Properties> filesInformation;
    
    private static  RegisterFileManager fileManagerUtil;
     
    private RegisterFileManager(){
        this.filesRegistered   = new ArrayList<>();
        this. filesInformation = new HashMap<>();
    }
    
    public static RegisterFileManager getInstance(){ 
        if(fileManagerUtil==null){
            fileManagerUtil = new RegisterFileManager();
        }
        return fileManagerUtil;
    }
     
    public void register(String fileName ){ 
        filesRegistered.add(fileName);
    }
    
    public String getGacelaEnvironmentHomePath(){
        String gacelaUserHomePath = System.getProperty("user.home") + File.separator + ".GacelaEnvironment";
        
        File folder = new File(gacelaUserHomePath);
        if(!folder.exists()){
            try {
                FileUtils.forceMkdir(folder);
            } catch (IOException ex) {
               // Logger.getLogger(RegisterFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        return gacelaUserHomePath;
    }
    
 
    
    
    public synchronized void addInformation(String fileId, String key, String value) {

        if(filesRegistered.contains(fileId)){ 

            if(!filesInformation.containsKey(fileId)){ 
               loadPropertiesFile(fileId);
            } 

            try{
            filesInformation.get(fileId).put(key, value);
            savePropertiesFile(fileId);
            }catch (Exception  e ){
            
            }

        }
   }
    
    public synchronized void addInformation(String fileId,   Map<Object,Object> mapValues) {

        if(filesRegistered.contains(fileId)){ 

            if(!filesInformation.containsKey(fileId)){ 
               loadPropertiesFile(fileId);
            } 
            
            if(mapValues!=null){
                for (Iterator<Object> it = mapValues.keySet().iterator(); it.hasNext();) {
                    Object key = it.next();
                    filesInformation.get(fileId).put(key, mapValues.get(key));
                }
                savePropertiesFile(fileId);
            }

        }
   }    


    public Properties getInformation(String fileId){

        Properties result = null;
        
        if(StringUtils.isNotEmpty(fileId) && filesRegistered.contains(fileId)){
            
            if(!filesInformation.containsKey(fileId)){
                loadPropertiesFile(fileId);
            }
            result = filesInformation.get(fileId);
        }
        
        return result;
    }
    
    public String getInformation(String fileId,String key){

        String result = null;
        
        if(StringUtils.isNotEmpty(fileId) && filesRegistered.contains(fileId)){
            
            if(!filesInformation.containsKey(fileId)){
                loadPropertiesFile(fileId);
            }
            
            result = filesInformation.get(fileId).getProperty(key);
            
        }
        
        return result;
    }    



    private void savePropertiesFile(String fileId) {
        
        try {
            
            if(filesInformation.containsKey(fileId)){
        
                Properties properties = filesInformation.get(fileId);
                File file = new File(getGacelaEnvironmentHomePath() + File.separator + fileId);
                if(!file.exists()){
                    FileUtils.writeStringToFile(file, "", "UTF-8");
                }
                properties.store(new FileOutputStream(file),"");
                
            }
            
        } catch (IOException ex) {
            //Logger.getLogger(RegisterFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    private void loadPropertiesFile(String fileId) {
        
        File file = new File(getGacelaEnvironmentHomePath() + File.separator + fileId);
        if(file.exists()){
            try {
                
                Properties properties = new Properties();
                properties.load(new FileInputStream(file));
                filesInformation.put(fileId, properties);
                
            } catch (IOException ex) {
                //Logger.getLogger(RegisterFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else{
            Properties properties =  createPropertiesFile(file);
            filesInformation.put(fileId, properties);
        }
    }
    
       
    /**
     * 
     * @param file 
     */
    private Properties createPropertiesFile(File file) {
       
        Properties properties = new Properties();
        try {
            FileUtils.writeStringToFile(file, "", "UTF-8"); 
            properties.store(new FileOutputStream(file),"");
            
        } catch (IOException ex) {
            //Logger.getLogger(RegisterFileManager.class.getName()).log(Level.SEVERE, null, ex);
        } 
        
        return properties;
        
    }
    

}
