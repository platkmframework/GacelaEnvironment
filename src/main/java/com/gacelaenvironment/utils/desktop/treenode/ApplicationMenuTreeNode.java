/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop.treenode;
 

/**
 *
 * @author Eduardo IT
 */
public class ApplicationMenuTreeNode  extends ApplicationTreeNode{
 
    
    public ApplicationMenuTreeNode(String treeParentNodeId, String label, String type,Object modelObject) { 
        super(treeParentNodeId, label, type, modelObject);
        this.userObject = modelObject; 
    }    
  
}
