/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.undoredo.bean.diagram;

import com.gacelaenvironment.undoredo.UndoRedoable;
import com.gacelaenvironment.undoredo.bean.UndoRedoBaseBean; 

public abstract class UndoRedoDiagramBean extends UndoRedoBaseBean{
 
    protected UndoRedoable undoRedoable;

    public UndoRedoDiagramBean(UndoRedoable undoRedoable) {
        this.undoRedoable = undoRedoable;
    }

    public UndoRedoable getUndoRedoable() {
        return undoRedoable;
    }
    
    

}
