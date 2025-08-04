/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean;
 
import com.gacelaenvironment.undoredo.bean.tree.UndoRedoTreeBeanI;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Eduardo IT
 * Created on 04-mar-2013, 3:40:43
 */
public class UndoRedoCreateModelObject implements UndoRedoTreeBeanI {

    List<UndoRedoCreateModelObjectBean> listUndoRedoCreateModelObjectBean;
     

    public UndoRedoCreateModelObject() {
        listUndoRedoCreateModelObjectBean = new ArrayList<>();
    }

     
    public UndoRedoCreateModelObject( boolean diagramOpened, String parentId,String modelId) {
         this(); 
         UndoRedoCreateModelObjectBean undoRedoCreateModelObjectBean = new UndoRedoCreateModelObjectBean(diagramOpened, parentId, modelId);
         listUndoRedoCreateModelObjectBean.add(undoRedoCreateModelObjectBean);
    }
    
    
    public void add( boolean diagramOpened, String parentId,String modelId) {
         UndoRedoCreateModelObjectBean undoRedoCreateModelObjectBean = new UndoRedoCreateModelObjectBean(diagramOpened, parentId, modelId);
         listUndoRedoCreateModelObjectBean.add(undoRedoCreateModelObjectBean);
    }

    public List<UndoRedoCreateModelObjectBean> getListUndoRedoCreateModelObjectBean() {
        return listUndoRedoCreateModelObjectBean;
    }

    public void setListUndoRedoCreateModelObjectBean(List<UndoRedoCreateModelObjectBean> listUndoRedoCreateModelObjectBean) {
        this.listUndoRedoCreateModelObjectBean = listUndoRedoCreateModelObjectBean;
    }

     
    
     
     

}
