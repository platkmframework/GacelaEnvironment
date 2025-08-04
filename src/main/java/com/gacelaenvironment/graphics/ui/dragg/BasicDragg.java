/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;
  
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape; 
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable; 


/**
 * Se usa cdo se hace move a un rectangulo, ya sea el de multiseleccion
 * como uno particular de una figura. En el caso de la figura no importa
 * si es de simulacion o una figura real
 * @author Eduardo IT
 * Created on 19-ago-2013, 23:42:10
 */
public abstract  class BasicDragg<E extends Seleccionable>  implements Dragg<E> {
      
    protected Seleccionable selShape;
    protected boolean simulacion;
    private DraggProcess draggProcess;

    public BasicDragg() {
        simulacion = false;
    }
    
    
    /**
     * 
     * @param sel
     * @param px
     * @param py
     * @param simulacion 
     */
    @Override
    public void setSelShape(E  sel, double px, double py, boolean simulacion) {

        this.simulacion = simulacion;
         
        if(!simulacion){
            this.selShape =   sel;
        }else{ 
            this.selShape = (Seleccionable)new Simulacion(createSimShape(sel)); 
        }
        
    }    
    
    
    /**
     * aunque el objeto selShape es de tipo CustomShape, a el solo se le 
     * asignan objetos de tipo Seleccionable o de simulacion.No hay
     * forma de que tenga otro tipo de objeto.
     * @param mouseX
     * @param mouseY
     * @param dx
     * @param dy 
     */
    @Override
    public void dragg(double mouseX, double mouseY, double dx, double dy) {
       
        if( this.selShape instanceof SimulacionI){
        
            ((SimulacionI) this.selShape).dragg(mouseX, mouseY, dx, dy);
        
        }else  if( this.selShape instanceof Seleccionable){
            
            java.awt.geom.Rectangle2D rect = ((CustomShape)this.selShape ).getBounds2D();
            double oldX = rect.getX();
            double oldY = rect.getY();
          
            
            ((Seleccionable) this.selShape).dragg(mouseX, mouseY, dx, dy);
            
            rect = ((CustomShape)this.selShape ).getBounds2D();
            oldX = rect.getX() - oldX;
            oldY = rect.getY() - oldY;
            
            if(mouseX<=0){
                oldX=0;
            }
            if(mouseY <=0){
                oldY=0;
            }    
            
            draggProcess.processMoveRelation(oldX, oldY);
//            if(this.selShape instanceof Relacionable){
//                Relacionable relacionable1 = (Relacionable) this.selShape;
//                
                
//                //por cda relacion
//                for (Relation relation : relacionable1.listRelationReferences()) {
//                    relation.actualizarRelacion(relacionable1);
//                }
//                
//                //si es contenedor actualiza la relacion de sus hijos
//                if(this.selShape instanceof Container){
//                    updateChildRelations((Container)this.selShape);
//                }
           
           }            

    }
    
    @Override
    public void close(){
        if( this.selShape instanceof SimulacionI){
            ((SimulacionI) this.selShape).release();
        }
        this.selShape = null;
    }

    @Override
    public CustomShape getDraggShape() {
        return (CustomShape)selShape;
    }
    
    

    protected abstract Seleccionable createSimShape(E shape) ;

    
    @Override
     public void setDraggProcess(DraggProcess draggProcess){
         this.draggProcess = draggProcess;
     }
     

 

 
    
}
