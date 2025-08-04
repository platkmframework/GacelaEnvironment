/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

import com.gacelaenvironment.graphics.geom.Line; 
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable; 
import java.awt.Color;

/**
 *
 * @author Eduardo IT
 * Created on 20-ago-2013, 13:36:42
 */
public class LineDragg  extends BasicDragg<Line.SelLine>{

    public LineDragg( ) {
        super();
    }

    
    @Override
    protected Seleccionable createSimShape(Line.SelLine shape) {
        
        Line.SelLine returnShape = null;
        
        Line.SelLine s = ((Line.SelLine)shape);

        int dragging = s.getDragging(); 

        double x1 = s.getX1();
        double y1  = s.getY1();
        double x2 = s.getX2();
        double y2  = s.getY2();

        if ( shape instanceof Line.McLine){
            returnShape = new Line.McLine(x1, y1, x2, y2);
        }else{
            returnShape = new Line.SelLine(x1, y1, x2, y2);
        }
        
        returnShape.setLineColor(Color.GRAY); 
        returnShape.setDragging(dragging);
                
        returnShape.setContainsPointDist1(shape.getContainsPointDist1());
        returnShape.setContainsPointDist2(shape.getContainsPointDist2());
        
        return returnShape;
        
    }
 
 

    
}
