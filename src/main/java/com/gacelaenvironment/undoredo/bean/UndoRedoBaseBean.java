/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean;
 
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public abstract class UndoRedoBaseBean implements UndoRedoBean{
    
    private Map<String,Object> mapObject;

    
    public void addObject(String modelId, Object Object){
    
        if(mapObject==null){
            mapObject = new HashMap<>();
        }
        
        if(!mapObject.containsKey(modelId)){
            mapObject.put(modelId, Object);
        }
          
    }
    
    public Map<String, Object> getMapObject() {
        return mapObject;
    }

    public void setMapObject(Map<String, Object> mapObject) {
        this.mapObject = mapObject;
    }
    
    
    
}
