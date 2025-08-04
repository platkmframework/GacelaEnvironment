/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean;
 
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.undoredo.UndoRedoable;
import com.gacelaenvironment.undoredo.bean.diagram.UndoRedoDiagramBean;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Eduardo IT
 */
public class UndoRedoModifyModelObject extends UndoRedoDiagramBean{
     
    
    //private  NameVO modelElementNew;
    private List<ObjectConfigInfo> listObjectConfigInfo;
    
    //private  NameVO modelElementOld;
    //private ObjectConfigInfo oldObjectConfigInfo;

    
    public UndoRedoModifyModelObject(UndoRedoable undoRedoable,ObjectConfigInfo objectConfigInfoo  ) {
        
        super(undoRedoable);  
        listObjectConfigInfo = new ArrayList<>();
        listObjectConfigInfo.add(objectConfigInfoo); 
        
    }
    
    public UndoRedoModifyModelObject( List<ObjectConfigInfo> plistObjectConfigInfo ) {
        
        super(null);  
        listObjectConfigInfo = plistObjectConfigInfo;
        
    }    
    
    
    public UndoRedoModifyModelObject( ObjectConfigInfo objectConfigInfogInfo  ) 
    { 
        this(null, objectConfigInfogInfo); 
    }

    public List<ObjectConfigInfo> getListObjectConfigInfo() {
        return listObjectConfigInfo;
    }

    public void setListObjectConfigInfo(List<ObjectConfigInfo> listObjectConfigInfo) {
        this.listObjectConfigInfo = listObjectConfigInfo;
    }

 
 
    
}
