/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
 
package com.gacelaenvironment.undoredo.bean;
  
import com.gacelaenvironment.undoredo.UndoRedoable;
import com.gacelaenvironment.undoredo.bean.diagram.UndoRedoDiagramBean;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Eduardo IT
 */
public class UndoRedoPositionModelObject extends UndoRedoDiagramBean{
      
    private List<UndoRedoPositionBean> listUndoRedoPositionBean;
   
 
    public UndoRedoPositionModelObject(UndoRedoable undoRedoable,UndoRedoPositionBean undoRedoPositionBean  ) {
        
        super(undoRedoable);  
        listUndoRedoPositionBean = new ArrayList<>();
        listUndoRedoPositionBean.add(undoRedoPositionBean); 
        
    }
    
    public UndoRedoPositionModelObject(UndoRedoable undoRedoable, List<UndoRedoPositionBean> plistUndoRedoPositionBean ) {
        
        super(undoRedoable);  
        listUndoRedoPositionBean = plistUndoRedoPositionBean;
        
    }    
    
    
    public UndoRedoPositionModelObject( UndoRedoPositionBean undoRedoPositionBean  ) 
    { 
        this(null, undoRedoPositionBean); 
    }

    public List<UndoRedoPositionBean> getListUndoRedoPositionBean() {
        return listUndoRedoPositionBean;
    }

    public void setListUndoRedoPositionBean(List<UndoRedoPositionBean> listUndoRedoPositionBean) {
        this.listUndoRedoPositionBean = listUndoRedoPositionBean;
    }

 

 
 
    
}
