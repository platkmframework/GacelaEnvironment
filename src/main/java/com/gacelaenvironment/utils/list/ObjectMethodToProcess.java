/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.list;

/**
 *
 * @author Eduardo IT
 */
public class ObjectMethodToProcess{
    
    public static final String C_RETURN_LIST = "RETURN_LIST";
    public static final String C_RETURN_OBJECT = "RETURN_OBJECT";
    public static final String C_RETURN_MAP = "RETURN_MAP";
    

    public String modelAttributeName;//nombre del atributo
    public String returnType;//si retorna una lista
    public boolean isModelObject;//si es un objeto del modelo
    public boolean isSimpleObject;//si es un objeto que no es del modelo
    public boolean isJavaLangObject;//si es un objeto de java.lang

    public ObjectMethodToProcess(String attributeName,String returnType, boolean isModelObject, 
            boolean isSimpleObject, boolean isJavaLangObject) {
        this.modelAttributeName = attributeName;
        this.returnType = returnType;
        this.isModelObject = isModelObject;
        this.isSimpleObject = isSimpleObject;
        this.isJavaLangObject = isJavaLangObject;
    }


}
