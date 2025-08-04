/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean;
 
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.undoredo.UndoRedoable;
import com.gacelaenvironment.undoredo.bean.diagram.UndoRedoDiagramBean;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class UndoRedoDeleteModelObject extends UndoRedoDiagramBean{
    
    protected List<String> listDiagramsRemoved;
    protected List<ObjectConfigInfo> listObjectConfigInfo;
    
    
    public UndoRedoDeleteModelObject(UndoRedoable undoRedoable, List<String> eliminados,List<ObjectConfigInfo> listObjectConfigInfo) {
        super(undoRedoable);
        this.listDiagramsRemoved = eliminados;
        this.listObjectConfigInfo = listObjectConfigInfo;
    }

    public List<String> getListDiagramsRemoved() 
    {
        return listDiagramsRemoved;
    }

    public void setListDiagramsRemoved(List<String> listDiagramsRemoved) 
    {
        this.listDiagramsRemoved = listDiagramsRemoved;
    }

    public List<ObjectConfigInfo> getListObjectConfigInfo() 
    {
        return listObjectConfigInfo;
    }

    public void setListObjectConfigInfo(List<ObjectConfigInfo> listObjectConfigInfo) 
    {
        this.listObjectConfigInfo = listObjectConfigInfo;
    }
    
    
            
            
}
