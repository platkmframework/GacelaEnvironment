/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public class LogFileManager {
    
    private  final String C_LOG_FILE_NAME = "log";
    
    
    private LogFileManager() {
    }
    
//    public static void main(String[] arg){
//        LogFileManager.getInstance().saveLong("xxxxxxxxxxx df ");
//    }
    
    public void saveLong(String txt){
    
        if(!StringUtils.isEmpty(txt)){
            
            File file = new File(getGacelaEnvironmentHomePath() + File.separator + C_LOG_FILE_NAME);  
            try {

                if(file.exists()){
                    //chequear tamano 6mg ( 6* 1024 * 1024= 12288)
                   if(file.length()>12288){
                       //hacer backup
                       String backupName = Calendar.getInstance().get(Calendar.YEAR) + "_" + (Calendar.getInstance().get(Calendar.MONTH) + 1) + "_" + Calendar.getInstance().get(Calendar.DATE);
                       File backupFile = new File(file.getParentFile()  + File.separator + "log_backup_"+ backupName);
                       FileUtils.copyFile(file, backupFile);
                       FileUtils.writeLines(file, "UTF-8", new ArrayList());
                   } 
                }
                
                txt =   txt + "\n";
                FileOutputStream fileOutputStream =  new FileOutputStream(file,true);
                fileOutputStream.write(txt.getBytes());
                fileOutputStream.close();
                
//                FileUtils.writeStringToFile(file, txt, "UTF-8");
                
            } catch (IOException ex) {
                //Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
            }
        } 
        
    }
    
    
 
    
    
    public String getGacelaEnvironmentHomePath(){
        return   System.getProperty("user.home") + File.separator + ".GacelaEnvironment";
    }    
    
    public static LogFileManager getInstance() {
        return LogManagerHolder.INSTANCE;
    }


    
    private static class LogManagerHolder {

        private static final LogFileManager INSTANCE = new LogFileManager();
    }
}
