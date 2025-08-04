/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.handler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 * Clase que guarda la informacion para un objeto de modelo
 * en un diagrama, las relacions que tienen
 */
public class ModelObjectDiagramRelationBean {
    
    private String modelId;
    private String modelDiagramId;
    private Map<String,List<String>> mapRelations;//relation classname  e ids relacion del modelo

    public ModelObjectDiagramRelationBean() {
        
        mapRelations = new HashMap<>();
    }

    public void addRelation(String classRelationName, String relationId){
    
        List<String> relations = mapRelations.get(classRelationName);
        if(relations==null){
            relations = new ArrayList<> ();
            mapRelations.put(classRelationName,relations);
        }
        relations.add(relationId);
    }
    
        
    public Map<String, List<String>> getMapRelations() {
        return mapRelations;
    }

    public void setMapRelations(Map<String, List<String>> mapRelations) {
        this.mapRelations = mapRelations;
    }

    public String getModelDiagramId() {
        return modelDiagramId;
    }

    public void setModelDiagramId(String modelDiagramId) {
        this.modelDiagramId = modelDiagramId;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    boolean exists(String relationClassName, String relationId) {
        return (mapRelations.containsKey(relationClassName) &&
                mapRelations.get(relationClassName).contains(relationId));
        
        
    }


    
    
    
}
