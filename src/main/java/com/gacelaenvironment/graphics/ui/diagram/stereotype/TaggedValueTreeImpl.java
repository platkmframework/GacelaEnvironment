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
public class TaggedValueTreeImpl implements TaggedValueTree{

    public String getName() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public boolean isMultiple() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getStereotypeId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setStereotypeId(String stereotypeId) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<String> getSelectedTaggedValueId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setSelectedTaggedValueId(List<String> selectedValuesId) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void removeTaggedValueSelected() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

/**
        private TaggedValue taggedValue;

        private TaggedValueSelected taggedValueSelected;

        private String stereotypeId;


        public TaggedValueTreeImpl(org.gacelaenviroment.core.xml.performanceinfo.TaggedValue taggedValue,
                                                    TaggedValueSelected taggedValueSelected ) {

            this.taggedValue = taggedValue;
            this.taggedValueSelected = taggedValueSelected;
        }

        public String getName() {
            return taggedValue.getName();
        }

        public String getType() {
            return taggedValue.getType();
        }


        public List<Value> getValue() {
            return taggedValue.getValue();
        }

        public boolean isMultiple() {
            return taggedValue.isMultiple();
        }

        public List<String> getSelectedTaggedValueId() {
            if(taggedValueSelected!=null)
            return taggedValueSelected.getValueId();
            else
                return null;
        }

        public void setSelectedTaggedValueId(List<String> selectedValues) {
            if(taggedValueSelected==null)
                taggedValueSelected= new TaggedValueSelected();
            else
                taggedValueSelected.getValueId().clear();

            taggedValueSelected.getValueId().addAll(selectedValues);
        }


    public String getStereotypeId() {
        return this.stereotypeId;
    }

    public void setStereotypeId(String stereotypeId) {
        this.stereotypeId = stereotypeId;
    }

    public TaggedValueSelected getTaggedValueSelected() {
        return taggedValueSelected;
    }

    public void setTaggedValueSelected(TaggedValueSelected taggedValueSelected) {
        this.taggedValueSelected = taggedValueSelected;
    }

    public void removeTaggedValueSelected() {
         taggedValueSelected=null;
    }

    public TaggedValue getTaggedValue() {
        return taggedValue;
    }

    public void setTaggedValue(TaggedValue taggedValue) {
        this.taggedValue = taggedValue;
    }
*/
}
