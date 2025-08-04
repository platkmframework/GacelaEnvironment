/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.util;

import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.Line.CustomMcLine;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable;
import com.gacelaenvironment.graphics.geom.util.GeometricUtil;
import com.gacelaenvironment.model.ModelBoundLine;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lostuti
 */
public class GraphicUtil {
 
    
    /**
     * 
     * @param modelBoundLineList
     * @return 
     */
     public static List<CustomMcLine> convertirACusCustomMcLine(List<ModelBoundLine> modelBoundLineList){
    
        List<CustomMcLine>lineas = new ArrayList<CustomMcLine>();
        for (ModelBoundLine modelBoundLine :  modelBoundLineList) {
            String orientation = modelBoundLine.isHorizontalLine()? Line.CustomMcLine.HORIZONTAL: Line.CustomMcLine.VERTICAL;
            CustomMcLine customMcLine = new CustomMcLine(modelBoundLine.getX(), modelBoundLine.getY(), 
                                                modelBoundLine.getEndX(), modelBoundLine.getEndY(), orientation);
            
            lineas.add(customMcLine);
        }  
        
        return lineas;
 
    
    }

     /**
      * 
      * @param primerRelacionable
      * @param segundoRelacionable
      * @param relationLines
      * @return 
      */
    public static List<CustomMcLine> initRectLine(Relacionable primerRelacionable, Relacionable segundoRelacionable, 
                                            List<CustomMcLine> relationLines) {
         
        
        if(primerRelacionable.equals(segundoRelacionable)){ 
            
        }else{
            //de la manera en que se hace la conexion de relacion
            //se pueden eliminar las ultimas lineas que queden dentro
            //de la ultima figura, siempre y cuando no quede mas de dos  lineas
            
            if (relationLines.size()>2){
                Rectangle2D rectangle2D = ((Shape)segundoRelacionable).getBounds2D(); 

                for (int i = relationLines.size(); i>0; i--) {
                    CustomMcLine customMcLine = relationLines.get(i-1);
                    if(GeometricUtil._checkLineInsideRectangle(customMcLine, rectangle2D)){
                        if (relationLines.size()>2){
                            relationLines.remove(customMcLine);
                        }else{
                            break;
                        }
                    }
                } 
                
                rectangle2D = ((Shape)primerRelacionable).getBounds2D(); 
                for (int i = 0; i<relationLines.size(); i++) {
                    CustomMcLine customMcLine = relationLines.get(i);
                    if(GeometricUtil._checkLineInsideRectangle(customMcLine, rectangle2D)){
                        if (relationLines.size()>2){
                            relationLines.remove(customMcLine);
                        }else{
                            break;
                        }
                    }
                } 
            }
                 
        }
        return relationLines;
    }

    /**
     * se crean dos lineas de tipo rectas
     * @param firstRectangle
     * @param secondRectangle
     * @return 
     */
    public static List<CustomMcLine> boundByRectLine(Rectangle2D firstRectangle, Rectangle2D secondRectangle) {
        
        List<CustomMcLine> listCustomLines = new ArrayList<CustomMcLine>();
        
        double firstRectangleX = firstRectangle.getCenterX();
        double firstRectangleY = firstRectangle.getCenterY();
        
        double secondRectangleX = secondRectangle.getCenterX();
        double secondRectangleY = secondRectangle.getCenterY();
        
        
        CustomMcLine auxCustomMcLine = new CustomMcLine(firstRectangleX, firstRectangleY, 
                                                    secondRectangleX, firstRectangleY, CustomMcLine.HORIZONTAL);
        listCustomLines.add(auxCustomMcLine);
        
        
        auxCustomMcLine = new CustomMcLine(secondRectangleX, firstRectangleY, 
                                                    secondRectangleX, secondRectangleY, CustomMcLine.VERTICAL);
                
        
        listCustomLines.add(auxCustomMcLine);
        
        return listCustomLines;
        
    }
}
