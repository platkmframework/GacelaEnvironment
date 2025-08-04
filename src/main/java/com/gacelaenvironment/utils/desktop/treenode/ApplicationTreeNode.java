/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop.treenode;
 

/**
 * @author Eduardo IT
 * 
 */
public class ApplicationTreeNode  extends GacelaMutableTreeNode{
     
    private String label;
    private String type;
  
    public ApplicationTreeNode(String treeNodeId, String treeNodeParentId, String label, String type, Object obj) {
        super(treeNodeId, treeNodeParentId, null, null, false);
        this.label = label;
        this.type = type;
    }    
    
    public ApplicationTreeNode( String treeNodeParentId, String label, String type, Object obj) {
        super(treeNodeParentId, null, null, false,obj);
        this.label = label;
        this.type = type;
    }    
   

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }  

   
}
