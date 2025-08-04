/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.graphics.ui.diagram.stereotype;

import java.util.List; 

/**
 *
 * @author Eduardo IT
 */
public interface TaggedValueTree {

    public String getName();
    public String getType();
    //public List<Value> getValue();
    public boolean isMultiple();
    public String getStereotypeId();
    public void setStereotypeId(String stereotypeId);

    public List<String> getSelectedTaggedValueId();
    public void setSelectedTaggedValueId(List<String> selectedValuesId);

    //public TaggedValueSelected getTaggedValueSelected(); 
    //public void setTaggedValueSelected(TaggedValueSelected taggedValueSelected);

    public void removeTaggedValueSelected();
 

    //public TaggedValue getTaggedValue();
    //public void setTaggedValue(TaggedValue taggedValue);
    

}
