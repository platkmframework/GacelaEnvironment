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
public class SterereotypeTree {


    public String stereotypeId;
    public boolean hasChildValueSelected;

    public String getStereotypeId() {
        return stereotypeId;
    }

    public void setStereotypeId(String stereotypeId) {
        this.stereotypeId = stereotypeId;
    }

    public boolean isHasChildValueSelected() {
        return hasChildValueSelected;
    }

    public void setHasChildValueSelected(boolean hasChildValueSelected) {
        this.hasChildValueSelected = hasChildValueSelected;
    }


    @Override
    public String toString() {
        return  getStereotypeId();
    }

 


}
