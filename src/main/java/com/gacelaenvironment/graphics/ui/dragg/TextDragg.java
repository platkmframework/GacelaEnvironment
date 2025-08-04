/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;
 
import com.gacelaenvironment.graphics.geom.Text;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable; 
import java.awt.Color;

/**
 *
 * @author Eduardo IT
 * Created on 20-ago-2013, 13:36:42
 */
public class TextDragg  extends BasicDragg<Text.SelText>{

    public TextDragg( ) {
        super();
    }

    
    @Override
    protected Seleccionable createSimShape(Text.SelText shape) {
        
        Text.SelText returnShape = null;
          
        returnShape = new Text.SelText(shape.x, shape.y, shape.getText(), shape.getGraphics2D(), shape.getFont());
        returnShape.setLineColor(Color.GRAY); 
        returnShape.setContainsPointDist(shape.getContainsPointDist()); 
        
        return returnShape;
        
    }
 
 

    
}
