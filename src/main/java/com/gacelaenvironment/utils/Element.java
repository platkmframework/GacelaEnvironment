/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;
 

/**
 *
 * @author Eduardo IT
 * Created on 26-dic-2012, 2:21:17
 */
public class Element {

    private String parentId;
    private String id;
    private Object text;  
    private Object values; //valores adicionales que pueden ser cualqueir cosa

    public Element(String id, Object text) {
        super();
        this.id = id;
        this.text = text;
    }

    public Element(String id, Object text,Object values) {
        this(id, text);
        this.values = values;
    }

    public Element(String parentId, String id, Object text,Object values) {
        this(id, text,values);
        this.parentId = parentId;
    }

    public Object getValues() {
        return values;
    }

    public void setValues(Object values) {
        this.values = values;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Object getText() {
        return text;
    }

    public void setText(Object text) {
        this.text = text;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }


    @Override
    public String toString() {
        return text!=null?text.toString():"";
    }




}
