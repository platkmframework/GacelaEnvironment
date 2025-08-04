/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.handler;

import java.util.HashMap;
import java.util.Map;

/**
 * Informa de las relaciones de un objeto de modelo
 * que no estan includas en un diagrama
 * @author Eduardo IT
 */
public class ModelObjectRelationsHiddenBean {
    
    private String modelId;
    private String diagramId;
    
     private Map<String, String > mapHiddenRelations; //relation id  y otra parte de larelacion objeto model

    public ModelObjectRelationsHiddenBean() {
       mapHiddenRelations = new HashMap< >();
    }
    
    
    public void addHiddenRelation(String modelRelationId, String modelObjectOtherSideId){
     
            mapHiddenRelations.put(modelRelationId,modelObjectOtherSideId);
        
    }
    
 

    public String getDiagramId() {
        return diagramId;
    }

    public void setDiagramId(String diagramId) {
        this.diagramId = diagramId;
    }

    public Map<String, String> getMapHiddenRelations() {
        return mapHiddenRelations;
    }

    public void setMapHiddenRelations(Map<String, String> mapHiddenRelations) {
        this.mapHiddenRelations = mapHiddenRelations;
    }

 

 

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }
    
    
            
    
}
