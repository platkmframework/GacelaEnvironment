/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.handler.bean;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public class CopyPasteResultBean {
    
    
    private List<String> listmodelObjectClonedIds;
    private Map<String,String> auxMapIdentifiers;
    private List<String> listDiagramIds;
    
    
    
    public Map<String, String> getAuxMapIdentifiers() {
        return auxMapIdentifiers;
    }

    public void setAuxMapIdentifiers(Map<String, String> auxMapIdentifiers) {
        this.auxMapIdentifiers = auxMapIdentifiers;
    }

    public List<String> getListmodelObjectClonedIds() {
        return listmodelObjectClonedIds;
    }

    public void setListmodelObjectClonedIds(List<String> listmodelObjectClonedIds) {
        this.listmodelObjectClonedIds = listmodelObjectClonedIds;
    }

    public List<String> getListDiagramIds() {
        return listDiagramIds;
    }

    public void setListDiagramIds(List<String> listDiagramIds) {
        this.listDiagramIds = listDiagramIds;
    }
    
    
    
}
