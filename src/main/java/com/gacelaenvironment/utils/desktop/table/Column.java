/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.table;

/**
 *
 * @author zilber
 */
public class Column {

    Integer number;
    String name;
    String methodName;

    public Column(Integer number, String name, String methodName) {
        this.number = number;
        this.name = name;
        this.methodName = methodName;
    }

    public Object getMethod(Object field) {
        return null;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }
}
