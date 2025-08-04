/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
 
package com.gacelaenvironment.undoredo.bean.tree;
 
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import java.util.List;


/**
 *Usado en el paste del arbol
 * @author Eduardo IT
 */
public class UndoRedoTreeCopyPasteBean implements UndoRedoTreeBeanI{
        
     
    private List<String> listModelIds;
    private List<ObjectConfigInfo> listObjectConfigInfo;
    private String modelParentId;

    private List<String> listDiagramIds;
    
    public UndoRedoTreeCopyPasteBean(List<String> listModelIds) {
        this.listModelIds = listModelIds;
    }

    public List<String> getListModelIds() {
        return listModelIds;
    }

    public void setListModelIds(List<String> listModelIds) {
        this.listModelIds = listModelIds;
    }

    public List<ObjectConfigInfo> getListObjectConfigInfo() {
        return listObjectConfigInfo;
    }

    public void setListObjectConfigInfo(List<ObjectConfigInfo> listObjectConfigInfo) {
        this.listObjectConfigInfo = listObjectConfigInfo;
    }

    public String getModelParentId() {
        return modelParentId;
    }

    public void setModelParentId(String modelParentId) {
        this.modelParentId = modelParentId;
    }

    public List<String> getListDiagramIds() {
        return listDiagramIds;
    }

    public void setListDiagramIds(List<String> listDiagramIds) {
        this.listDiagramIds = listDiagramIds;
    }



   

    
    
}
