/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.list;
 
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class NameVO extends Object implements IObjectVO{

    public static final String C_ACTION_NEW = "ACTION_NEW";
    public static final String C_ACTION_UPDATE = "ACTION_UPDATE";
    public static final String C_ACTION_DELETE = "ACTION_DELETE";
     
    protected boolean modelObject = true; 
    List<ObjectMethodToProcess> listObjectMethodToProcess;    
    
    private String id;
    private String name;
    
    protected String action = null;

    protected List<String> listAttributesName;
    
    
    
    public NameVO() { 
        
        this.listObjectMethodToProcess = new ArrayList<>();
        this.listAttributesName = new ArrayList<>();


        this.listAttributesName.add("id");
        this.listAttributesName.add("name");
         
    }
    
    
    
    @Override
    public String getAction() {
        return action;
    }

    @Override
    public void setAction(String action) {
        this.action = action;
    }
    
    @Override
    public void setDeleteAction(){
        this.action = C_ACTION_DELETE;
    }

 @Override
    public void setNewAction(){
        this.action = C_ACTION_NEW;
    }
    
    
    @Override
    public void setUpdateAction(){
        if(!isNewAction()){
            this.action = C_ACTION_UPDATE;
        }
    }
    
    @Override
    public boolean isNewAction(){
        return C_ACTION_NEW.equals(this.action);
    } 
    
    
    @Override
    public boolean isDeleteAction(){
        return C_ACTION_DELETE.equals(this.action);
    }
    
    @Override
    public boolean isUpdateAction(){
        return C_ACTION_UPDATE.equals(this.action);
    }    
    
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    

    
    
    /**
     * 
     * @param modelAttributeName
     * @param returnType
     * @param isModelObject es objeto del modelo
     * @param isSimpleObject es un objeto simple
     * @param isJavaLangObject es un objeto de java
     */
    protected void addObjectMethodToProcess(String modelAttributeName,String returnType,
        boolean isModelObject,boolean isSimpleObject,boolean isJavaLangObject){
    
        listObjectMethodToProcess.add(new ObjectMethodToProcess(modelAttributeName, returnType, 
                        isModelObject, isSimpleObject, isJavaLangObject));
    }
    
    
    public List<ObjectMethodToProcess> getListObjectMethodToProcess() {
        return listObjectMethodToProcess;
    }    
    

    public List<String> getListAttributesName() {
        return listAttributesName;
    }

    public void setListAttributesName(List<String> listAttributesName) {
        this.listAttributesName = listAttributesName;
    }

 
    
    
}
