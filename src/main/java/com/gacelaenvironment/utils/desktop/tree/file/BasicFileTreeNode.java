/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.tree.file;

import javax.swing.tree.DefaultMutableTreeNode;

/**
 *
 * @author Eduardo IT
 */
public abstract class BasicFileTreeNode extends DefaultMutableTreeNode{
    
    private  String id;
    private  String fileName;
    private  boolean selected;
    private  boolean fileNode;
    
    public BasicFileTreeNode(Object userObject, String id,String fileName, boolean fileNode) {
        super(userObject); 
        
        this.id = id;
        this.fileName = fileName;
        this.fileNode = fileNode;
        
    }
    
    
    public BasicFileTreeNode(String id,String fileName, boolean fileNode) {
        this(null, id,fileName, fileNode); 
        
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
 
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public boolean isFileNode() {
        return fileNode;
    }

    public void setFileNode(boolean fileNode) {
        this.fileNode = fileNode;
    }

 
    
}
