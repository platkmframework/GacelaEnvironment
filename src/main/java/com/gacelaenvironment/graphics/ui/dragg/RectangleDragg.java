/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

import com.gacelaenvironment.graphics.geom.Rectangle;  
import com.gacelaenvironment.graphics.geom.custom.ContRectangle;
import com.gacelaenvironment.graphics.geom.custom.ListRectangle;
import java.awt.Color; 

/**
 * Se usa cdo se hace move a un rectangulo, ya sea el de multiseleccion
 * como uno particular de una figura. En el caso de la figura no importa
 * si es de simulacion o una figura real
 * @author Eduardo IT
 * Created on 19-ago-2013, 23:42:10
 */
public class RectangleDragg extends BasicDragg<Rectangle.SelRectangle> {
       
    /**
     * que contenga a todos los seleccionados
     */
    public RectangleDragg() {  
        super();
    }    
 
    /**
     * 
     * @param sel
     * @return 
     */
    @Override
    public Rectangle.SelRectangle createSimShape(Rectangle.SelRectangle  sel) {
  
        Rectangle.SelRectangle returnShape = null;
        
        if(sel  instanceof ContRectangle){
        
            ContRectangle c = (ContRectangle)sel;

            int dragging = c.getDragging();
            double minHeight = c.getMinHeight();
            double minWidth  = c.getMinWidth();

            double x = c.getX();
            double y = c.getY();
            double height = c.getHeight();
            double width  = c.getWidth();

            ContRectangle simContRect = null;
            if ( sel instanceof ListRectangle) {
                simContRect = new ListRectangle(x, y, width, height, Color.GRAY,null,null,null){
                    
                    @Override
                    protected void coordenadasExtremas() { 
                    }

                    @Override
                    protected void ajustarFigura() { 
                    }
                     
                };
            }else{
                //se sobre escribe el metodo para que no ajuste las coordenadas
                //y asi, el simulador se ajuste por los valores que tiene
                //cuando se crea
                simContRect = new ContRectangle(x, y, width, height, Color.GRAY,null,null,null){

                    @Override
                    protected void coordenadasExtremas() { 
                    }

                    @Override
                    protected void ajustarFigura() {
                       
                        double auxWidth = width;
                        double auxHeight = height;
                        double auxX = this.x;
                        double auxY = this.y;

                        if( dragging==0){

                            if (this.x  >minX){
                                double desX = minX -this.x;//diferencia de distancia aun entre minimo y la 'x'
                                auxWidth = width -desX; //tamano verdadero 
                                auxX = (int)minX; //valor del minimo 

                            }

                            if (this.y  >minY){
                                double desY = minY -this.y;//diferencia de distancia aun entre minimo y x
                                auxHeight = height -desY; //tamano verdadero 
                                auxY = (int)minY; //valor del minimo 
                            }
                        }

                        if( dragging==1){

                            if ((x+ auxWidth) <maxX){
                                //se calcula el width maximo para ponerlo

                                auxWidth = maxX - x ;
                            }

                            if (this.y >minY){
                                double desY = minY -this.y;//diferencia de distancia aun entre minimo y x
                                auxHeight = height -desY; //tamano verdadero 
                                auxY = (int)minY; //valor del minimo 
                            }
                        }                

                        if( dragging==2){

                            if ((x+ auxWidth) <maxX){
                                //se calcula el width maximo para ponerlo 
                                auxWidth = maxX - x ;
                            }

                            if ((y+ auxHeight) <maxY){
                                //se calcula el Height maximo para ponerlo 
                                auxHeight = maxY - y ;
                            }
                        }


                        if( dragging==3){

                            if (this.x >minX){
                                double desX = minX -this.x;//diferencia de distancia aun entre minimo y la 'x'
                                auxWidth = width -desX; //tamano verdadero 
                                auxX= (int)minX; //valor del minimo 

                            }

                            if ((y+ auxHeight) <maxY){
                                //se calcula el Height maximo para ponerlo 
                                auxHeight = maxY - y ;
                            }
                        } 


                        this.width = (int)auxWidth;
                        this.height = (int)auxHeight;

                        this.x = (int)auxX;
                        this.y = (int)auxY; 
                    }
                    
                    
                    
                };
            }
            simContRect.setMinWidth(minWidth);
            simContRect.setMinHeight(minHeight);
            simContRect.setDragging(dragging);
            simContRect.minX = c.minX;
            simContRect.minY = c.minY;
            simContRect.maxX = c.maxX;
            simContRect.maxY = c.maxY;
            simContRect.setContainsPointDist(sel.getContainsPointDist());
        
            returnShape = simContRect;

        }else if ( sel instanceof Rectangle.SelRectangle) {
            
            //cualquier clase que sea SElRectangle y una particularidad
            //para las que tengan McRectangle. Aqui se pueden adicionar mas            
          
            int dragging = sel.getDragging();
            double minHeight = sel.getMinHeight();
            double minWidth  = sel.getMinWidth();

            double x = sel.getX();
            double y  = sel.getY();
            double height = sel.getHeight();
            double width  = sel.getWidth();

            Rectangle.SelRectangle simSelRect;
            if ( sel instanceof Rectangle.McRectangle) {
                simSelRect = new Rectangle.McRectangle(x, y, width, height, Color.GRAY,null,null,null);
            }else{
                simSelRect = new Rectangle.SelRectangle(x, y, width, height, Color.GRAY,null,null,null);
            }
            simSelRect.setMinWidth(minWidth);
            simSelRect.setMinHeight(minHeight);
            simSelRect.setDragging(dragging);  
            simSelRect.setContainsPointDist(sel.getContainsPointDist());
             
            returnShape = simSelRect;

        }
        
        
        
        return returnShape;
        
    }


 
    
        
    
 
    
}
