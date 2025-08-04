/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean.diagram;

import com.gacelaenvironment.graphics.geom.bean.ContainedShape;
import com.gacelaenvironment.graphics.geom.bean.Position; 
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable; 
import com.gacelaenvironment.graphics.geom.ifaces.Relation;
import com.gacelaenvironment.undoredo.UndoRedoable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public class UndoRedoDiagramMoveBean extends UndoRedoDiagramBean{
    
    private Map<CustomShape,Position> posicionInicial;
    private Map<CustomShape,Position> posicionFinal;
    
    private Map<CustomShape,Container> padreInicial;
    private Map<CustomShape,Container> padreFinal;        

    public UndoRedoDiagramMoveBean(UndoRedoable undoRedoable) {
        super(undoRedoable);
        posicionInicial = new HashMap<>();
        posicionFinal = new HashMap<>();
        
        padreInicial = new HashMap<>();
        padreFinal = new HashMap<>();
    }
 

    /**
     * Si es un relacionable  y sus relaciones no forman
     * parte de las inicializadas para guardar informacion
     * la guarda
     * @param figuras 
     */ 
    public void setPosicionInicial(List  figuras) {
        
        if(figuras!=null){
            for (Object customShape : figuras) {
                //si es relacionable ajustar sus relaciones
                if(customShape instanceof Relacionable){
                    for (Relation relation : ((Relacionable)customShape).listRelationReferences()) {
                        if(!posicionInicial.containsKey((CustomShape)relation)){
                            posicionInicial.put((CustomShape)relation, ((CustomShape)relation).getPosition());
                        }
                    }
                }
                //ajustando la figura
                posicionInicial.put((CustomShape)customShape, ((CustomShape)customShape).getPosition());
                includingContainedRelation(customShape,posicionInicial);
                
            }
        }
         
    }
    
    
    /**
     * 
     * @param figuras 
     */
    public void setPosicionFinal(List  figuras) {
        
        if(figuras!=null){
            for (Object customShape : figuras) {
                //si es relacionable ajustar sus relaciones
                if(customShape instanceof Relacionable){
                    for (Relation relation : ((Relacionable)customShape).listRelationReferences()) {
                        if(!posicionFinal.containsKey((CustomShape)relation)){
                            posicionFinal.put((CustomShape)relation, ((CustomShape)relation).getPosition());
                        }
                    }
                }
                //ajustando la figura
                posicionFinal.put((CustomShape)customShape, ((CustomShape)customShape).getPosition());
                
                includingContainedRelation(customShape,posicionFinal);
            }
        }
         
    }

    public void setPadreInicial(CustomShape childShape, Container padreInicial){
        this.padreInicial.put(childShape, padreInicial);
    }
    
    public void setPadreFinal(CustomShape childShape, Container padreFinal){
        this.padreFinal.put(childShape, padreFinal);
    }    
    
    public Map<CustomShape, Position> getPosicionFinal() {
        return posicionFinal;
    }

    public Map<CustomShape, Position> getPosicionInicial() {
        return posicionInicial;
    }

    public Map<CustomShape, Container> getPadreFinal() {
        return padreFinal;
    }

    public void setPadreFinal(Map<CustomShape, Container> padreFinal) {
        this.padreFinal = padreFinal;
    }

    public Map<CustomShape, Container> getPadreInicial() {
        return padreInicial;
    }

    public void setPadreInicial(Map<CustomShape, Container> padreInicial) {
        this.padreInicial = padreInicial;
    }
 
 
//    public void clean() {
//        
//        posicionInicial.clear();
//        posicionFinal.clear();
//        
//        padreInicial.clear();
//        padreFinal.clear();
//        
//    }

    private void includingContainedRelation(Object customShape, Map<CustomShape, Position> mapPosition) {
        
        if(customShape instanceof Container){
            List<ContainedShape>  list = ((Container)customShape).getContainedShapes();
            if(list!=null){
                for (int i = 0; i < list.size(); i++) {
                    
                    ContainedShape containedShape = list.get(i);
                    
                    if(containedShape.getCustomShape() instanceof Relacionable){
                        for (Relation relation : ((Relacionable)containedShape.getCustomShape()).listRelationReferences()) {
                            if(!mapPosition.containsKey((CustomShape)relation)){
                                mapPosition.put((CustomShape)relation, ((CustomShape)relation).getPosition());
                            }
                        }
                    }            
                    includingContainedRelation(containedShape.getCustomShape(),mapPosition);
                      
                }
            }

        }
    }

 
        
            
}
