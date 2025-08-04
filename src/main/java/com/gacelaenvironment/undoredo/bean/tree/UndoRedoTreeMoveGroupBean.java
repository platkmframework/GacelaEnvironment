/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.undoredo.bean.tree;
  
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduardo IT
 * Created on 04-mar-2013, 3:38:27
 */
public class UndoRedoTreeMoveGroupBean implements UndoRedoTreeBeanI {
 
    
    private List<UndoRedoTreeMoveBean> elements;
 
    public UndoRedoTreeMoveGroupBean(){ 
        this.elements = new ArrayList<UndoRedoTreeMoveBean>();
    }
    
    
    public void addMoveElement(UndoRedoTreeMoveBean moveElement){
        this.elements.add(moveElement);
    }

    public List<UndoRedoTreeMoveBean> getElements() {
        return elements;
    }

    public void setElements(List<UndoRedoTreeMoveBean> elements) {
        this.elements = elements;
    }

  
     
    


}
