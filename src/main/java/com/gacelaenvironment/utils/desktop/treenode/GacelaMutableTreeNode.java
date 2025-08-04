/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.treenode;
 
import java.util.Collections;
import java.util.Comparator; 

/**
 *
 * @author Eduardo IT
 */
public class GacelaMutableTreeNode extends BaseMutableTreeNode {
    
    //simple class name
    protected String modelClassName;
     
    private boolean separator;
    private  String separatorTreeNodeId = null;
    private String treeBelongId = null;
    //private String filePath;
    //private String fileName;
    //private String treeName;
    //private boolean rootNode;
   // private boolean appFolder;
    //private boolean file;

    public GacelaMutableTreeNode(String treeNodeId, String treeNodeParentId, String modelId, String modelParentId, boolean model) {
        super(treeNodeId, treeNodeParentId, modelId, modelParentId, model);
    }

  

//    public GacelaMutableTreeNode(String pelementClassName, String idParentNode, String gacelaParentId,
//                                    String treeBelongId) {
//	 this.treeNodeId = Util.generateId();
//         this.modelClassName = pelementClassName;
//         this.treeNodeParentId = idParentNode;
//         this.modelParentId = gacelaParentId;
//         this.treeBelongId = treeBelongId;
//         
//    }
    public GacelaMutableTreeNode(String treeNodeParentId, String modelId, String modelParentId, boolean model, Object obj) {
        super(treeNodeParentId, modelId, modelParentId, model, obj);
    }

    /**
     * 
     * @param treeNodeParentId
     * @param modelId
     * @param modelParentId
     * @param modelClassName
     * @param model
     * @param separator
     * @param separatorTreeNodeId
     * @param treeBelongId 
     */
    public GacelaMutableTreeNode(String treeNodeParentId, String modelId, String modelParentId, String modelClassName, boolean model, boolean separator, String separatorTreeNodeId, String treeBelongId) {
        this(null, treeNodeParentId, modelId, modelParentId, modelClassName, model, separator,treeBelongId);
        this.treeNodeId = "treeNode_" + generateId();
        this.separatorTreeNodeId = separatorTreeNodeId;
    }
    
    public GacelaMutableTreeNode(String treeNodeId, String treeNodeParentId, 
                                  String modelId,String modelParentId,String modelClassName,  
                                  boolean model, boolean separator ,String treeBelongId) {
	
        super(treeNodeId, treeNodeParentId, modelId, modelParentId, model);
        this.modelClassName = modelClassName; 
        this.separator = separator;
        this.treeBelongId = treeBelongId; 
    }  
    
    
    //contructor para los ficheros en el arbol de las aplicaciones 
    
//    public GacelaMutableTreeNode(String filePath, String fileName, String treeNodeParentId, 
//                                  String treeName, boolean isFile, boolean rootNode, boolean appFolder, boolean pbpm) {
//	 
//        this.filePath =  filePath; 
//        this.fileName = fileName;
//        this.treeNodeParentId = treeNodeParentId;
//        this.treeName  = treeName; 
//        this.file     = isFile; 
//        this.rootNode  = rootNode;
//        this.appFolder = appFolder;
//        this.bpm = pbpm;
//         
//    }        
 
   
 
    public boolean isSeparator() {
        return separator;
    }

    public void setSeparator(boolean separator) {
        this.separator = separator;
    }

    /**
     * simple class name
     * @return 
     */
    public String getModelClassName() {
        return modelClassName;
    }

    /**
     * simple class name
     * @param modelClassName 
     */
    public void setModelClassName(String modelClassName) {
        this.modelClassName = modelClassName;
    }

   

    public String getSeparatorTreeNodeId() {
        return separatorTreeNodeId;
    }

    public void setSeparatorTreeNodeId(String separatorTreeNodeId) {
        this.separatorTreeNodeId = separatorTreeNodeId;
    }
    
    
    public void sort(Comparator comparator){
        if(children!=null){
            Collections.sort(children, comparator); 
        }
    
    }

    public String getTreeBelongId() {
        return treeBelongId;
    }

    public void setTreeBelongId(String treeBelongId) {
        this.treeBelongId = treeBelongId;
    }
 
 
}
