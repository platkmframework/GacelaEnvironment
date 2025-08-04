/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.diagram;

import com.gacelaenvironment.graphics.geom.bean.Position;
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;   
import com.gacelaenvironment.graphics.geom.ifaces.Relation;
import com.gacelaenvironment.undoredo.bean.diagram.UndoRedoDiagramMoveBean;
import com.gacelaenvironment.undoredo.process.UndoRedoProcessI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


/**
 *
 * @author Eduardo IT
 */
public abstract class UndoRedoMoveProcess implements UndoRedoProcessI<UndoRedoDiagramMoveBean> {
 
    public UndoRedoMoveProcess( ) { 
    }
     
    /**
     * 
     * @param accpetClass
     * @return 
     */
    @Override
    public boolean accept(Class accpetClass) {
        return UndoRedoDiagramMoveBean.class.isAssignableFrom(accpetClass);
    }

    /**
     * volver a poner las figuras en la posicion inicial
     * @param undoRedoMoveShape 
     */
    @Override
    public void undo(UndoRedoDiagramMoveBean undoRedoMoveShape) {
        
        List<CustomShape> listOrdered = orderShapes(undoRedoMoveShape.getPosicionInicial());
        for (int i = 0; i < listOrdered.size(); i++) {
            CustomShape customShape = listOrdered.get(i);
            
//        for (Iterator<CustomShape> it = undoRedoMoveShape.getPosicionInicial().keySet().iterator(); it.hasNext();) {
//            CustomShape customShape = it.next();
//            Position  position = undoRedoMoveShape.getPosicionInicial().get(customShape);
//            customShape.setPosition(position); 
            
            //ver si tenia un padre
            Container padreInicial = undoRedoMoveShape.getPadreInicial().get(customShape);
            Container padreFinal   = undoRedoMoveShape.getPadreFinal().get(customShape);
            
            //1- tenia padre incial y padre final
            //2- tenia padre incial y NO final
            //3-No tenia padre inicial tiene padre final 
            
            if(padreInicial != null && padreFinal != null){
                
                //ponerlo en el padre anterior
                //padreFinal.childRemoveNotify(customShape.getId()); 
                customShape.moveNotify(padreInicial);
                //adicionandolo al nuevo padre 
                //padreInicial.add(customShape);
                //customShape.setParent(padreInicial);
                
            }else if(padreInicial != null){
                // poner en le padre, ya no queda libre
                padreInicial.add(customShape); 
                customShape.setParent(padreInicial); 
                undoRedoMoveShape.getUndoRedoable().removeShape(customShape);
            
            }else if(padreFinal != null){
                //a dejar sin padre, quedando libre
                padreFinal.childRemoveNotify(customShape.getId());  
                //customShape.removeNotify();
                customShape.setParent(null);
                undoRedoMoveShape.getUndoRedoable().addShape(customShape);
            }
            
        }
          
        undoRedoMoveShape.getUndoRedoable().reDraw();
        
    }

    
    /**
     * poner  las figuras en la posicion final
     * @param undoRedoMoveShape 
     */
    @Override
    public void redo(UndoRedoDiagramMoveBean undoRedoMoveShape) {
         
        List<CustomShape> listOrdered = orderShapes(undoRedoMoveShape.getPosicionFinal());
        for (int i = 0; i < listOrdered.size(); i++) {
            CustomShape customShape = listOrdered.get(i);  
            
        //for (Iterator<CustomShape> it = undoRedoMoveShape.getPosicionFinal().keySet().iterator(); it.hasNext();) {
        //    CustomShape customShape = it.next();
//            Position  position = undoRedoMoveShape.getPosicionFinal().get(customShape);
//            customShape.setPosition(position); 
//            
            //ver si tenia un padre
            Container padreInicial = undoRedoMoveShape.getPadreInicial().get(customShape);
            Container padreFinal = undoRedoMoveShape.getPadreFinal().get(customShape);
            
            //1- tenia padre incial y padre final
            //2- tenia padre incial y NO final
            //3-No tenia padre inicial tiene padre final 
            
            if(padreInicial != null && padreFinal != null){
                
                //eliminandolo del padre
                //padreInicial.childRemoveNotify(customShape.getId()); 
                customShape.moveNotify(padreFinal);
                //adicionandolo al nuevo padre 
                //padreFinal.add(customShape);
                //customShape.setParent(padreFinal);
                
            }else if(padreInicial != null){
                //quitarlo del padre, queda libre
                padreInicial.childRemoveNotify(customShape.getId());  
                customShape.setParent(null); 
                undoRedoMoveShape.getUndoRedoable().addShape(customShape);
            
            }else if(padreFinal != null){
                //sin padre inicial, tiene un padre
                padreFinal.add( customShape);
                customShape.setParent(padreFinal);
                undoRedoMoveShape.getUndoRedoable().removeShape(customShape,false);
            }
            
            
            
        }
          
        undoRedoMoveShape.getUndoRedoable().reDraw();
         
       
    }
    
    
    public List<CustomShape> orderShapes( Map<CustomShape, Position> mapPosition) {
        List<CustomShape> relations = new ArrayList<>();
        List<CustomShape> listShapes = new ArrayList<>();
        
        for (Iterator<CustomShape> it = mapPosition.keySet().iterator(); it.hasNext();) {
            CustomShape customShape = it.next();
            if(customShape instanceof Relation){
                relations.add(customShape);
            }else{
                listShapes.add(customShape);
            }
        }
        
        listShapes.addAll(relations);
        return listShapes;
        
    }
    
    
}
