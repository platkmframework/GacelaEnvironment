/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop.treenode;
 
import java.util.GregorianCalendar;
import java.util.Random;
import javax.swing.tree.DefaultMutableTreeNode;


/**
 *
 * @author Eduardo IT
 */
public class BaseMutableTreeNode extends DefaultMutableTreeNode {
    
    protected String treeNodeId;
    protected String treeNodeParentId;
    
    protected String modelId;
    protected String modelParentId;
     
    protected boolean model;
    protected boolean cuted;
    
    /**
     * 
     * @param treeNodeParentId
     * @param modelId
     * @param modelParentId
     * @param model 
     */
    public BaseMutableTreeNode(String treeNodeParentId, String modelId, String modelParentId,boolean model) {
        this(null, treeNodeParentId, modelId, modelParentId, model);
         this.treeNodeId = "treeNode_" + generateId();
    }  
    
    public BaseMutableTreeNode(String treeNodeParentId, String modelId, String modelParentId,boolean model, Object obj) {
        this(null, treeNodeParentId, modelId, modelParentId, model,obj);
        this.treeNodeId = "treeNode_" + generateId();
    }      

    /**
     * 
     * @param treeNodeId
     * @param treeNodeParentId
     * @param modelId
     * @param modelParentId
     * @param model 
     */
    public BaseMutableTreeNode(String treeNodeId, String treeNodeParentId, String modelId, String modelParentId,boolean model) {
        this.treeNodeId = treeNodeId;
        this.treeNodeParentId = treeNodeParentId;
        this.modelId = modelId;
        this.modelParentId = modelParentId;
        this.model = model;
    }
    
    /**
     * 
     * @param treeNodeId
     * @param treeNodeParentId
     * @param modelId
     * @param modelParentId
     * @param model
     * @param obj 
     */
    public BaseMutableTreeNode(String treeNodeId, String treeNodeParentId, String modelId, String modelParentId, 
            boolean model, Object obj) {
        
        super(obj); 
        this.treeNodeId = treeNodeId;
        this.treeNodeParentId = treeNodeParentId;
        this.modelId = modelId;
        this.modelParentId = modelParentId;
        this.model = model;
    }    
    
    
    

    public String getTreeNodeId() {
        return treeNodeId;
    }

    public void setTreeNodeId(String treeNodeId) {
        this.treeNodeId = treeNodeId;
    }

    public String getTreeNodeParentId() {
        return treeNodeParentId;
    }

    public void setTreeNodeParentId(String treeNodeParentId) {
        this.treeNodeParentId = treeNodeParentId;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public String getModelParentId() {
        return modelParentId;
    }

    public void setModelParentId(String modelParentId) {
        this.modelParentId = modelParentId;
    }

    public boolean isModel() {
        return model;
    }

    public void setModel(boolean model) {
        this.model = model;
    }

    

    public boolean isCuted() {
        return cuted;
    }

    public void setCuted(boolean cuted) {
        this.cuted = cuted;
    }
    
    public String generateId() {
        Integer rand = new Random().nextInt();
        if (rand < 0) {
            rand *= -1;
        }
        return String.valueOf(new GregorianCalendar().getTimeInMillis()) + rand;
    }    
    
}
