/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

/**
 *
 * @author Eduardo IT
 */
public interface SimulacionI {
    
    public void dragg(double mouseX, double mouseY, double dx, double dy); 
    
    public void release();
    
}
