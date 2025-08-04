/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
package com.gacelaenvironment.utils.list;

/**
 * Se utiliza cuando se borra una relacion y hay 
 * que eliminar las referncias de las partes de la relacion
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public class PartRelationReferences {
    
    
    private String relationId;
    private String relationClassName;
    private String modelPartClientId;
    private String modelPartSupplier;

    public PartRelationReferences(String relationId, String relationClassName, String modelPartClientId, String modelPartSupplier) {
        this.relationId = relationId;
        this.relationClassName = relationClassName;
        this.modelPartClientId = modelPartClientId;
        this.modelPartSupplier = modelPartSupplier;
    }

    
    
    
    public PartRelationReferences() {
    }

    
    
    
    public String getModelPartClientId() {
        return modelPartClientId;
    }

    public void setModelPartClientId(String modelPartClientId) {
        this.modelPartClientId = modelPartClientId;
    }

    public String getModelPartSupplier() {
        return modelPartSupplier;
    }

    public void setModelPartSupplier(String modelPartSupplier) {
        this.modelPartSupplier = modelPartSupplier;
    }

    public String getRelationClassName() {
        return relationClassName;
    }

    public void setRelationClassName(String relationClassName) {
        this.relationClassName = relationClassName;
    }

    public String getRelationId() {
        return relationId;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }
    
    
    
    
}
