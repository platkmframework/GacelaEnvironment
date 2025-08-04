/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;
  
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable;

/**
 *
 * @author Eduardo IT
 * @param <E>
 */
public interface Dragg<E extends Seleccionable> {
    
    public void setSelShape(E sel, double mouseX, double mouseY, boolean simulacion);
            
    public void dragg(double mouseX, double mouseY,double dx, double dy);
    
    public CustomShape getDraggShape();
    
     public void close();

    public void setDraggProcess(DraggProcess aThis);

  
}
