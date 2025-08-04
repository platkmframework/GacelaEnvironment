/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.process;

import com.gacelaenvironment.undoredo.bean.UndoRedoBean;



/**
 *
 * @author Eduardo IT
 * @param <E>
 */
public interface UndoRedoProcessI<E extends UndoRedoBean> {
    
    
    public boolean accept(Class accpetClass);
    
    public void undo(E undoRedoBean);
    
    public void redo(E undoRedoBean);
    
    
}
