/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.undoredo.bean;

import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class UndoRedoPositionBean {
    
    private long oldPosition;
    private long newPosition; 
    private Object positionObject;
    
    public UndoRedoPositionBean() {
    }

    public UndoRedoPositionBean(Object positionObject, long oldPosition, long newPosition) {
        this.positionObject = positionObject;
        this.oldPosition = oldPosition;
        this.newPosition = newPosition;
    }

    public long getOldPosition() {
        return oldPosition;
    }

    public void setOldPosition(long oldPosition) {
        this.oldPosition = oldPosition;
    }

    public long getNewPosition() {
        return newPosition;
    }

    public void setNewPosition(long newPosition) {
        this.newPosition = newPosition;
    }

    public Object getPositionObject() {
        return positionObject;
    }

    public void setPositionObject(Object positionObject) {
        this.positionObject = positionObject;
    }

    
}
