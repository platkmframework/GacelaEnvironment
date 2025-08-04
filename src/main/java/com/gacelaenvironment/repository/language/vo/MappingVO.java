/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
 

package com.gacelaenvironment.repository.language.vo;

import com.gacelaenvironment.utils.list.NameVO;

public class MappingVO extends NameVO {

    public MappingVO() {
        super();
    }
  
    protected boolean primitive;
    protected boolean array;
 
    /**
     * Gets the value of the primitive property.
     * 
     */
    public boolean isPrimitive() {
        return primitive;
    }

    /**
     * Sets the value of the primitive property.
     * 
     */
    public void setPrimitive(boolean value) {
        this.primitive = value;
    }

    /**
     * Gets the value of the array property.
     * 
     */
    public boolean isArray() {
        return array;
    }

    /**
     * Sets the value of the array property.
     * 
     */
    public void setArray(boolean value) {
        this.array = value;
    }

}
