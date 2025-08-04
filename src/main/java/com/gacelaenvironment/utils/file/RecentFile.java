/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;
 
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class RecentFile {

    private  final String C_RECENT_FILE_NAME = "recentfiles.ge";
    private  final String C_LAST_FOLDER_PATH = "lastfolderpath.ge"; 

    private String recentFileName = null;
    
    private  List recentFileList;
    
    private  List recentPath;
 
    
    public RecentFile() {
        this.recentFileName = C_RECENT_FILE_NAME;
    }
    
    public RecentFile(String precentFileName) {
        this.recentFileName = precentFileName;
    }    
    
     
    public String getGacelaEnvironmentHomePath(){
        return   System.getProperty("user.home") + File.separator + ".GacelaEnvironment";
    }
    
    public  void cleanLastFolderPath(){
         saveLastFolderPath(null);    
    }
    
    
    public  String getLastFolderPath(){

        if(recentPath == null){
            File file = new File(getGacelaEnvironmentHomePath() + File.separator + C_LAST_FOLDER_PATH);
            if(file.exists()){
                try {
                    recentPath = FileUtils.readLines(file, "UTF-8");
                } catch (IOException ex) {
                   // Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return recentPath!=null && recentPath.size()>0?recentPath.get(0).toString():"";
    }  
    
    
    
    public  void saveLastFolderPath(String path) {
        
        if(!StringUtils.isEmpty(path)){
            File file = new File(getGacelaEnvironmentHomePath() + File.separator + C_LAST_FOLDER_PATH);  
            try {

                if(recentPath == null){
                    recentPath = new ArrayList();
                }else{
                    recentPath.clear(); 
                }    
                recentPath.add(path); 
                 

                FileUtils.writeLines(file, "UTF-8", new ArrayList());
                FileUtils.writeLines(file, "UTF-8",recentPath);

            } catch (IOException ex) {
               // Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
            }
        } 
    }    
    
    

    public  void saveRecentFile(String recentFile){

        if(StringUtils.isNotEmpty(recentFile)){
            File file = new File(getGacelaEnvironmentHomePath() + File.separator + getRecentFileName());
            List line = null;

            try {

                if(file.exists()){
                  line =  FileUtils.readLines(file, "UTF-8");
                  line.remove(recentFile);
                  line.add(recentFile);

                  if(line.size()>5){
                      line.remove(0);
                  }

                }else{
                  line = new ArrayList();
                  line.add(recentFile);
                }

                FileUtils.writeLines(file, "UTF-8", line);

                if(recentFileList==null){
                    recentFileList = new ArrayList();
                }

                recentFileList.clear();
                recentFileList.addAll(line);

            } catch (IOException ex) {
                //Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
            }
        }


    }

    public  List recentFile(){

        if(recentFileList == null){
            File file = new File(getGacelaEnvironmentHomePath() + File.separator + getRecentFileName());
            if(file.exists()){
                try {
                    recentFileList = FileUtils.readLines(file, "UTF-8");
                } catch (IOException ex) {
                  //  Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return recentFileList;
    }

    public  String getFileNameAt(int parseInt) {
        if(recentFileList != null &&  ( parseInt>-1 && parseInt < recentFileList.size()) ){
            return recentFileList.get(parseInt).toString();
        }else{
            return null;
        }
    }

    public  void removeFromList(int parseInt) {
        if(recentFileList != null &&  ( parseInt>-1 && parseInt < recentFileList.size()) ){
            recentFileList.remove(parseInt);
            updateFile();
              
        }
    }
    
    public  void removeFromList(String fullFileName) { 
            recentFileList.remove(fullFileName);
            updateFile();
         
    }    

    private  void updateFile() {
        File file = new File(getGacelaEnvironmentHomePath() + File.separator + getRecentFileName()); 

        try {

            if(file.exists()){
                FileUtils.writeLines(file, "UTF-8", new ArrayList());
                FileUtils.writeLines(file, "UTF-8",recentFileList);
              
            }
            
        } catch (IOException ex) {
            //Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public void updateRecentMenuOption(JMenu mnOpenRecent, ActionListener gv) {
        List list =  recentFile();
        if (list != null) {
            mnOpenRecent.removeAll();
            for (int i = list.size() - 1; i > -1; i--) {
                Object object = list.get(i);
                String auxFileName = object.toString();
                auxFileName = auxFileName.substring(auxFileName.lastIndexOf(File.separator) + 1);
                //auxFileName = auxFileName.substring(0,auxFileName.lastIndexOf("."));

                JMenuItem mi = new JMenuItem(auxFileName);
                mi.addActionListener(gv);
                mi.setActionCommand("RECENTFILES-" + i);

                mnOpenRecent.add(mi);

            }
        }
    }

    public String getRecentFileName() {
        return recentFileName;
    }

    public void setRecentFileName(String recentFileName) {
        this.recentFileName = recentFileName;
    }
    
    
    

}
