/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.undoredo.bean.tree;

import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import javax.swing.JTree;

/**
 *
 * @author Eduardo IT
 * Created on 04-mar-2013, 3:36:19
 */
public class UndoRedoTreeMoveBean {
    
    
    private String modelId = null;
    private String modelOldParentId = null;
    private String modelNewParentId = null;
             
    private GacelaMutableTreeNode treeNode = null;
    private GacelaMutableTreeNode oldParentTreeNode = null;
    private GacelaMutableTreeNode newParentTreeNode = null;
    protected final JTree tree;

    
    public UndoRedoTreeMoveBean(JTree tree) {
        this.tree = tree;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public String getModelNewParentId() {
        return modelNewParentId;
    }

    public void setModelNewParentId(String modelNewParentId) {
        this.modelNewParentId = modelNewParentId;
    }

    public String getModelOldParentId() {
        return modelOldParentId;
    }

    public void setModelOldParentId(String modelOldParentId) {
        this.modelOldParentId = modelOldParentId;
    }
 

    public GacelaMutableTreeNode getTreeNode() {
        return treeNode;
    }

    public void setTreeNode(GacelaMutableTreeNode treeNode) {
        this.treeNode = treeNode;
    }

    public GacelaMutableTreeNode getNewParentTreeNode() {
        return newParentTreeNode;
    }

    public void setNewParentTreeNode(GacelaMutableTreeNode newParentTreeNode) {
        this.newParentTreeNode = newParentTreeNode;
    }

    public GacelaMutableTreeNode getOldParentTreeNode() {
        return oldParentTreeNode;
    }

    public void setOldParentTreeNode(GacelaMutableTreeNode oldParentTreeNode) {
        this.oldParentTreeNode = oldParentTreeNode;
    }

    public JTree getTree() {
        return tree;
    }
    
     

}
