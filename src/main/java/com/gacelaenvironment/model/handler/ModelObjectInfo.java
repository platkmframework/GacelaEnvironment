/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.model.handler;
 

/**
 *
 * @author Eduardo  IT
 */
public class ModelObjectInfo {

    private   Object modelObject;
    private   String modelFilePath;

    public ModelObjectInfo(Object modelObject, String modelFilePath) {
        this.modelObject = modelObject;
        this.modelFilePath = modelFilePath;
    }

    public Object getModelObject() {
        return modelObject;
    }

    public void setModelObject(Object modelObject) {
        this.modelObject = modelObject;
    }

    public String getModelFilePath() {
        return modelFilePath;
    }

    public void setModelFilePath(String modelFilePath) {
        this.modelFilePath = modelFilePath;
    }
    
    
    
}
