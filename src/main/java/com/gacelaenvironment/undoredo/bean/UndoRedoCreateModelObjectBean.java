/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean;

import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo; 



/**
 *
 * @author Eduardo IT
 * Created on 04-mar-2013, 3:40:43
 */
public class UndoRedoCreateModelObjectBean  {

     String parentId;
     String modelId;
     
     ObjectConfigInfo objectConfigInfo;
     private   boolean diagramOpened;

    public UndoRedoCreateModelObjectBean( boolean diagramOpened, String parentId,String modelId) {
        this.diagramOpened = diagramOpened;
        this.parentId = parentId;
        this.modelId = modelId;
    }

    
    public boolean isDiagramOpened() {
        return diagramOpened;
    }

    public void setDiagramOpened(boolean diagramOpened) {
        this.diagramOpened = diagramOpened;
    }
     
     
 

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public ObjectConfigInfo getObjectConfigInfo() {
        return objectConfigInfo;
    }

    public void setObjectConfigInfo(ObjectConfigInfo objectConfigInfo) {
        this.objectConfigInfo = objectConfigInfo;
    }

    
    
     
     

}
