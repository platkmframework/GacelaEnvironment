/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.tree.file;


/**
 *
 * @author Eduardo IT
 */
public class FileTreeNode extends BasicFileTreeNode {

    public static final String C_EQUAL = "EQUAL";
    public static final String C_NEW = "NEW";
    public static final String C_DIFFERENT = "DIFFERENT";
    
    public String status = null;

    public FileTreeNode( String id, String fileName, boolean fileNode,String status) {
        super(id, fileName, fileNode);
        this.status = status;
    }

    public FileTreeNode(Object userObject, String id, String fileName, boolean fileNode,String status) {
        super(userObject, id, fileName, fileNode);
        this.status = status;
    }

    
    public FileTreeNode(String id, String fileName, boolean fileNode) {
        super(id, fileName, fileNode);
    }

    public FileTreeNode(Object userObject, String id, String fileName, boolean fileNode) {
        super(userObject, id, fileName, fileNode);
    }
    
  

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
    
}
