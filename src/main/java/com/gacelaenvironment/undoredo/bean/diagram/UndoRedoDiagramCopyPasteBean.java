/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

 
package com.gacelaenvironment.undoredo.bean.diagram;

import com.gacelaenvironment.undoredo.UndoRedoable;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class UndoRedoDiagramCopyPasteBean extends UndoRedoDiagramBean{
    
      protected List<ObjectConfigInfo> listObjectConfigInfo;  

    public UndoRedoDiagramCopyPasteBean(UndoRedoable undoRedoable,
                List<ObjectConfigInfo> listObjectConfigInfo) {
        super(undoRedoable); 
        this.listObjectConfigInfo = listObjectConfigInfo;
    }

    public List<ObjectConfigInfo> getListObjectConfigInfo() {
        return listObjectConfigInfo;
    }

    public void setListObjectConfigInfo(List<ObjectConfigInfo> listObjectConfigInfo) {
        this.listObjectConfigInfo = listObjectConfigInfo;
    }
 
            
            
}
