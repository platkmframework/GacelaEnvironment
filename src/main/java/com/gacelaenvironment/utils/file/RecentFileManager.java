/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public class RecentFileManager {
    
    public static final String C_GACELA = "GACELA";
    public static final String C_EDITOR = "EDITOR";
    
    Map<String, RecentFile> mapRecentFile = null;
    
    private RecentFileManager() {
        
        mapRecentFile = new HashMap<String, RecentFile>();
        //por defecto
        
        mapRecentFile.put(C_GACELA, new RecentFile());
        mapRecentFile.put(C_EDITOR, new RecentFile("editor_recent_file"));
        
    }
    
    public static RecentFileManager instance() {
        return RecentFileManagerHolder.INSTANCE;
    }

    public RecentFile gacela() {
        return mapRecentFile.get(C_GACELA);
    }
    
    public RecentFile editor() {
        return mapRecentFile.get(C_EDITOR);
    }    
    
    private static class RecentFileManagerHolder {

        private static final RecentFileManager INSTANCE = new RecentFileManager();
    }
    
 
    
    public  String getLastFolderPath(String app){
        
        RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
             return recentFile.getLastFolderPath();
        }
        
        return null;
    }
    
    
    public  void saveLastFolderPath(String app,String path) {
        RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
              recentFile.saveLastFolderPath(path);
        } 
    }
    
     public  void saveRecentFile(String app,String recentFileName){
         RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
              recentFile.saveRecentFile(recentFileName);
        } 
     }
     
     
     public  List recentFile(String app){
        RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
             return recentFile.recentFile();
        }
        
        return null;         
     }
     
    public  String getFileNameAt(String app, int parseInt) {
        RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
             return recentFile.getFileNameAt(parseInt);
        }
        
        return null;
    }
    
    public  void removeFromList(String app,int parseInt) {
         RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
              recentFile.removeFromList(parseInt);
        }         
    }
    
    public  void removeFromList(String app,String fullFileName) {
    
        RecentFile recentFile = mapRecentFile.get(app);
        if(recentFile!=null){
              recentFile.removeFromList(fullFileName);
        } 
        
    }
            
    
}
