/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.MultiLine; 
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable;
import java.awt.Color;

/**
 *
 * @author Eduardo IT
 * Created on 29-ago-2013, 2:43:52
 */
public class MultiLineDragg extends BasicDragg<MultiLine.SelMultiLine> {
 
    public MultiLineDragg() {
        super();
    }

    @Override
    protected Seleccionable createSimShape(MultiLine.SelMultiLine shape) {

        MultiLine.SelMultiLine returnShape = null; 

        if(shape instanceof MultiLine.McMultiLne){
            
            returnShape = new MultiLine.McMultiLne( shape.getLineForm());
            MultiLine.McMultiLne mcShape = (MultiLine.McMultiLne)shape;
            
            for (int i = 0; i < mcShape.getLineList().size(); i++) {
                Line.CustomMcLine line = mcShape.getLineAt(i);

                Line.CustomMcLine mcLine = new Line.CustomMcLine(line.getX1(), line.getY1(), line.getX2(), line.getY2(),line.getOrientation());
                mcLine.setDragging(line.getDragging());
                mcLine.setContainsPointDist1(line.getContainsPointDist1());
                mcLine.setContainsPointDist2(line.getContainsPointDist2());
                returnShape.addLine(mcLine); 
            }
            
        }else{
            
            returnShape = new MultiLine.SelMultiLine( shape.getLineForm());
            
            for (int i = 0; i < shape.getLineList().size(); i++) {
                Line.SelLine line = shape.getLineAt(i);

                Line.SelLine mcLine = new Line.SelLine(line.getX1(), line.getY1(), line.getX2(), line.getY2());
                returnShape.addLine(mcLine); 
            } 
        }
        returnShape.setLineColor(Color.GRAY);
        returnShape.setDragging(shape.getDragging());
        returnShape.setContainsPointDist(shape.getContainsPointDist());
        
        return returnShape;
        
    }

    
    /**
     * 
     * @param sel
     * @param px
     * @param py
     * @param simulacion 
     */
    @Override
    public void setSelShape(MultiLine.SelMultiLine sel, double px, double py, boolean simulacion) {
        this.simulacion = simulacion;
         
        if(!simulacion){
            this.selShape =   sel;
        }else{
            
            this.selShape =  new Simulacion(createSimShape(sel)){

                @Override
                public void release() {
                    
                    ((MultiLine.SelMultiLine)simShape).getLineList().clear();
                    super.release();
                }
            
            }; 
        }
        
    }


    

    
    
    
}
