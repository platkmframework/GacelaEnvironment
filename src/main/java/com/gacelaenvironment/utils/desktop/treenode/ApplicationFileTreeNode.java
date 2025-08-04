/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop.treenode;
 
import java.io.File; 

/**
 *
 * @author Eduardo IT
 */
public class ApplicationFileTreeNode extends ApplicationTreeNode{

    private String filePath;
    private String fileName; 
   
    
    /**
     * 
     * @param file
     * @param treeNodeParentId
     * @param type:bpm, page
     */
    public ApplicationFileTreeNode(File file, String treeNodeParentId, String type) 
    { 
        super(treeNodeParentId, file.getName(), type,null); 
         
        this.filePath  = file.getAbsolutePath();
        this.fileName  = file.getName();  
    }

    
    public String getNameWithOutExt(String strFileName) {
        int ind = strFileName.lastIndexOf(".");
        if(ind>-1) 
            return strFileName.substring(0,ind);
        else return strFileName;
    }
    
    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
 
 
}  