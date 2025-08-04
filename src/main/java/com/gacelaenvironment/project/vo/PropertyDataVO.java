/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
 

package com.gacelaenvironment.project.vo;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List; 
public class PropertyDataVO  extends NameVO{
 
    protected String idArchitectureProperty;
    protected List<String> values;

    public PropertyDataVO() {
        super();
        addObjectMethodToProcess("values",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
    }

    

    /**
     * Gets the value of the idArchitectureProperty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdArchitectureProperty() {
        return idArchitectureProperty;
    }

    /**
     * Sets the value of the idArchitectureProperty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdArchitectureProperty(String value) {
        this.idArchitectureProperty = value;
    }

    /**
     * Gets the value of the values property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the values property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getValues() {
        if (values == null) {
            values = new ArrayList<String>();
        }
        return this.values;
    }

}
