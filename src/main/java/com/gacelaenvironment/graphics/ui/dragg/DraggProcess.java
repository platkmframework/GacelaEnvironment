/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.MultiLine;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable;  
import com.gacelaenvironment.graphics.geom.Rectangle;
import com.gacelaenvironment.graphics.geom.Text;
import com.gacelaenvironment.graphics.geom.bean.ContainedShape;
import com.gacelaenvironment.graphics.geom.common.CustomAssociated;
import com.gacelaenvironment.graphics.geom.custom.ListRectangle;
import com.gacelaenvironment.graphics.geom.custom.MultiLineRelation;
import com.gacelaenvironment.graphics.geom.ifaces.Contained;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.graphics.geom.ifaces.LastCustomMove;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable;  
import com.gacelaenvironment.graphics.geom.ifaces.Relation;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.Predicate;

/**
*Descripcion
 * 1-mousePressed
 *   -no hay elemento seleccionado, se libera la multiseleccion
 *   -si HAY elemento seleccionado:
 *     -Si el elemento forma parte de la multiseleccion
*           llamar a: currentDrawingPanel.Multiseleccion.init(x, y)
*      		buscar la x, y menor entre todos los seleccionados.
*      		buscar la x,y mayor entre todos los seleccionados
*      		crear un rectangulo que se inicie en x,y. Se toma como width y height, la resta de las xs, ys
*      -SI NO forma parte de la multiseleccion, eliminar los seleccioandos, undoSelectedShapes()
*
* 2-mouseDragged
*    Si hay multiseleccion entonces llamar a:
*     currentDrawingPanel.Multiseleccion.move(x, y)
*       -mueve al rectangulo
*
* 3-mouseReleased
*  si rSelection es null y existe multiseleccion
*  llamar a currentDrawingPanel.Multiseleccion.finisht(x, y)
*      si existen classRectangle, hacer el movimiento general de tipo 4
*      a el y a sus ovalos
*
* @author Eduardo IT
 * @author Eduardo IT
 * Created on 11-ago-2013, 1:11:19
 */
public class DraggProcess {
     
    
    //panel sobre cual se esta trabajando 
    //coordenadas iniciales del evento mousePressed
    double pressedX = 0;
    double pressedY = 0;
    
    double minX = 0;
    double minY = 0;    
     
    //List<RelationDistance> relationDistances;
   
    public boolean simulation;
    
    public Dragg draggCustomShape;
    public Container container;
    public Relacionable relacionable;
    
    public Map<Class, Dragg> draggMap;
    
    
    public List<Relation> listRelationToDragg;
    public Map<Relacionable, List<Relation>> mapActualizarRelacion;
    
    
    static String auxChildId = null;
    
    //para saber si se mueven todas las figuras completas no por ptos de movimientos
    //para poder encontrarles un nuevo contenedor
    protected boolean moveEntireShape = false;
    
    public DraggProcess() {  
        //relationDistances = new ArrayList<RelationDistance>(); 
        draggCustomShape = null;
        container  = null;
        relacionable = null;
        simulation = false;
        draggMap = new HashMap<>();
        
        listRelationToDragg = new ArrayList<>();
        mapActualizarRelacion = new HashMap<>();
        
       
    }

    
 

    /**
     * Proceso de creacion de un clase en el diagrama
     * @param x
     * @param y
     * @param listSelectedShapes
     * @param sim 
     */
    public void init(double x, double y,List<Seleccionable> listSelectedShapes, boolean sim) { 
        this.pressedX = x;
        this.pressedY = y;
        this.simulation = sim; 
        
        this.minX = 0;
        this.minY = 0;        
        this.draggCustomShape = null;
        this.container    = null;
        this.relacionable = null;
        //la opcion es crear una nueva clase
        //se crea un rectangulo auxiliar
        _initProcess(x,y,listSelectedShapes); 
        

    }

    
    /*
     * Proceso de arrastrar una clase del diagrama
    */
    public void dragg(double mouseX, double mouseY, double dx, double dy){
 
        if(draggCustomShape!=null){
            draggCustomShape.dragg(mouseX, mouseY, dx, dy); 
        }
        
    }
    
    
    /**
     * se acaba el arrastre y realiza los ajustes pasando por parametros
     * solo a las figuras cuyos padres no estan seleccionados. 
     * @param mouseX
     * @param mouseY
     * @param seleccionables 
     */
    public void finish(double mouseX, double mouseY, List<Seleccionable> seleccionables) {
         
        if(simulation){
            
            double dx = mouseX- pressedX;
            double dy = mouseY- pressedY;
            
            if(mouseX<0){
                 dx = -minX;
            }

            if(mouseY<0){
                 dy = -minY;
            }            
        
            if(draggCustomShape!=null){ 
                if(seleccionables!=null && !seleccionables.isEmpty()){
                    
                    if(seleccionables.size()>1){
                        //no se mueve ninguna figura si el rectangulo de simulacion
                        //se ubica en coordenadas negatvias
                        java.awt.geom.Rectangle2D rect = draggCustomShape.getDraggShape().getBounds2D();
                        if(rect.getX()<=0){
                            dx=0;
                        }
                        if(rect.getY() <=0){
                            dy=0;
                        }
                        
                        //operacion adicional por si la figura necesita algun procesamiento
                        //adicional cdo termina de moverse                        
                        moveAllSelected( mouseX, mouseY, dx, dy,seleccionables);
                    
                    }else{
                        
                        seleccionables.get(0).dragg(mouseX, mouseY, dx, dy);
                        
                        processLastCustomMove(seleccionables);
                        
                        //mover relaciones asociadas al seleccionable o a sus hijos
//                        List<Relation> listRelationToDragg = new ArrayList<Relation>();
//                        _moveRelations( seleccionables.get(0), listRelationToDragg,seleccionables);
//        
//                        for (int i = 0; i < listRelationToDragg.size(); i++) {
//                            Relation relation = listRelationToDragg.get(i);
//                            //java.awt.geom.Rectangle2D rect = relation.getBounds2D();
//                            //relation.getContainsPointDist().setLocation(Math.abs(rect.getX()-this.pressedX),Math.abs(rect.getY()-this.pressedY));
//                            //relation.setDragging(-1);
//                            //relation.dragg(mouseX, mouseY, dx, dy); 
//                            relation.move(dx, dy);
//                        }
                        processMoveRelation(dx, dy); 
                    } 
                    
                    
                 }
            }
        }else{
            processLastCustomMove(seleccionables);
        } 
    }
 
 
    /**
     * Para la accion de creacion de un rectangulo que contenga a las figuras
     * que se van a mover para cada rectangulo que se mueve se mueven todas sus relaciones.
     *
     * -la relacion tiene sus dos relacionables incluidos en la seleccion
     * -la relacion NO tiene el otro seleccionable incluido en la seleccion.
     *  .la relacion NO esta seleccionada:
     *     significa que NO se mueve la relacion y si se mueve el lado del propio relacionable
     *  .la relacion SI esta seleccionada
     *    significa que se mueve la relacion y el lado del otro relacionable
     * @param x
     * @param y
     * @param width
     * @param height
     */
    private void _initProcess(double x, double y, List<Seleccionable> listSelectedShapes) {
 
        Rectangle2D rectangle2D = null;
         
        if(listSelectedShapes.size()==1){
            
            moveEntireShape = listSelectedShapes.get(0).isMoveEntireShape();
            
            seekDraggShape(listSelectedShapes.get(0),x,y);
          
            if(draggCustomShape!=null)
            {  
                rectangle2D = ((java.awt.Shape) listSelectedShapes.get(0)).getBounds2D(); 
                minX = rectangle2D.getMinX();
                minY = rectangle2D.getMinY();
            }
          
        }else if (listSelectedShapes.size()>1){
             
            double maxX = 0;
            double maxY = 0;
            boolean minXfirstTime = true;
            boolean minYfirstTime = true;
            
            simulation = true;
        
            rectangle2D = null;
            moveEntireShape = true;
            for (Seleccionable seleccionable : listSelectedShapes) {
                rectangle2D = ((java.awt.Shape) seleccionable).getBounds2D(); 
                if(minXfirstTime || rectangle2D.getMinX()<minX){
                    minX =rectangle2D.getMinX();
                }
                if(minYfirstTime || rectangle2D.getMinY()<minY){
                    minY =rectangle2D.getMinY();
                }
                if(maxX==0 || rectangle2D.getMaxX()>maxX){
                    maxX =rectangle2D.getMaxX();
                }
                if(maxY==0 || rectangle2D.getMaxY()>maxY){
                    maxY = rectangle2D.getMaxY();
                }
                minXfirstTime = false;
                minYfirstTime = false;
                
//                if(!seleccionable.isMoveEntireShape() && moveEntireShape){
//                    moveEntireShape = false;
//                }
                

            }
            
            double width = maxX - minX;
            double height = maxY - minY;
            
            //rectangulo de simulacion
            Rectangle.SelRectangle selRec = new Rectangle.SelRectangle(minX,minY,width, height); 
            selRec.getContainsPointDist().setLocation(Math.abs(minX-x),Math.abs(minY-y)); 
            
            draggCustomShape = draggMap.get(Rectangle.SelRectangle.class);
            
            if(draggCustomShape==null){
                draggCustomShape = new  RectangleDragg();
                draggMap.put(Rectangle.SelRectangle.class, draggCustomShape);
            }
            
            draggCustomShape.setSelShape(selRec, x, y,simulation);  
            
            List removedRelations = new ArrayList(); 
            //eliminar todas las relaciones Y LOS CustomAssociated
            for (Seleccionable seleccionable : listSelectedShapes) {
                //rectangle2D = ((java.awt.Shape) seleccionable).getBounds2D();  
                if (seleccionable instanceof Relation || seleccionable instanceof CustomAssociated) {
                        removedRelations.add(seleccionable);
                }
            }
            listSelectedShapes.removeAll(removedRelations);  
            
            //si hay conained y no son todos se quita
            Collection listContained = CollectionUtils.select(listSelectedShapes, new Predicate() {

                @Override
                public boolean evaluate(Object o) {
                    return o instanceof Contained;
                }
            });
            
            if(listContained!=null && listContained.size()>0){
                if(listContained.size() != listSelectedShapes.size()){
                    listSelectedShapes.removeAll(listContained);
                }
            }
               
        }
        
        _moveRelations(listSelectedShapes); 
         
         
        //si es un  solo elemento, es listado, el  draggin es != de 4,
        //si la relacion es entre dos de sus contenidos
        //entonces es un mov por separado
        if(listSelectedShapes.size()==1 && listSelectedShapes.get(0) instanceof ListRectangle &&
                listSelectedShapes.get(0).getDragging()!=4){
            
            
            Predicate predicateById = new Predicate() {

                @Override
                public boolean evaluate(Object o) {
                   return ((CustomShape)o).getId().equals(auxChildId);
                }
            };            
            
            List<Relation> listRelationToMove = new ArrayList<>();
            ListRectangle listRect = (ListRectangle)listSelectedShapes.get(0);
            for (int i = 0; i < listRelationToDragg.size(); i++) {
                Relation relation = listRelationToDragg.get(i);
                auxChildId = ((CustomShape)relation.getStartRelacionable()).getId();
                if(listRect.findByPredicate(predicateById)!=null){
                    auxChildId = ((CustomShape)relation.getEndRelacionable()).getId();
                    if(listRect.findByPredicate(predicateById)!=null){
                        listRelationToMove.add(relation);
                    }
                }  
            }
            if(!listRelationToMove.isEmpty()){
                listRelationToDragg.removeAll(listRelationToMove);
                
                for (Relation relation : listRelationToMove) {
                    if(!mapActualizarRelacion.containsKey(relation.getStartRelacionable())){
                        mapActualizarRelacion.put(relation.getStartRelacionable(), new ArrayList<Relation>());
                    }
                    
                    if(!mapActualizarRelacion.containsKey(relation.getEndRelacionable())){
                        mapActualizarRelacion.put(relation.getEndRelacionable(), new ArrayList<Relation>());
                    }
                    
                    mapActualizarRelacion.get(relation.getStartRelacionable()).add(relation);
                    mapActualizarRelacion.get(relation.getEndRelacionable()).add(relation); 
                }
            }
        }
                      
                  
    }
    
    
    /**
     * 
     * -Por cada elemento seleccionado se buscan los rectangulos para ajustar
     *  su nueva posicion. Se guarda tambien en unodredo.
     * 
     * -Por cada rectangulo(debe ser por cada relacionable TODO) se guardan 
     *  las relaciones que fueron tambien
     *  seleccionadas para procesarlas en un segundo paso.
     * 
     * -Por cada rectangulo (debe ser por cada relacionable TODO) se guardan
     *  las relaciones que NO fueron seleccionadas para poder ponerlas en el
     *  undoredo y para procesar enlace con el rectangulo, que es el que se movio   
     * 
     * -Para cada relacion seleccionada se averigua si ambos relacionables estan
     *  en el movimiento.
     * -Si no estan los dos, la relacion actualiza el enlace con el relacionable
     *  que no estaba.
     * @param mouseX
     * @param mouseY
     * @param dx
     * @param dy
     * @param seleccionables 
     */
    public void moveAllSelected(double mouseX, double mouseY,double dx, double dy, List<Seleccionable> seleccionables) {
            
        //List<Relation> listRelationToDragg = new ArrayList<Relation>();
        
        //para cada elemento seleccionado
        for (int i = 0; i < seleccionables.size(); i++) {
            Seleccionable seleccionable =  seleccionables.get(i);
            
            //1-Mover la figura
            ((CustomShape)seleccionable).move(dx, dy);
            
            //_moveRelations(seleccionable, listRelationToDragg,seleccionables);
        }
        
        //operacion adicional por si la figura necesita algun procesamiento
        //adicional cdo termina de moverse
        processLastCustomMove(seleccionables);
        
        processMoveRelation(dx, dy); 
//        for (int i = 0; i < listRelationToDragg.size(); i++) {
//            Relation relation = listRelationToDragg.get(i);
//            //java.awt.geom.Rectangle2D rect = relation.getBounds2D();
//            //relation.getContainsPointDist().setLocation(Math.abs(rect.getX()-this.pressedX),Math.abs(rect.getY()-this.pressedY));
//            //relation.setDragging(-1);
//            //relation.dragg(mouseX, mouseY, dx, dy); 
//            relation.move(dx, dy);
//        }
        
//            //si es un rectangulo
//            if ( seleccionable instanceof Relation) { 
//                Relation relation = (Relation)seleccionable;
//                RelationDistance relationDistance = getShapeByIdentifier(relationDistances,relation.getId());
//
//            
//                //si los dos relacionables estan multiseleccionados o
//                //solo uno de ellos y la relacion esta multiseleccionada
//                //se mueven la lineas
//                if( relationDistance.isBothRelacionable() || relationDistance.isMultiSelected()){
//
//                    //para lograr que mueva toda la relacion
//                    java.awt.geom.Rectangle2D rect = relation.getBounds2D();
//                    relation.getContainsPointDist().setLocation(Math.abs(rect.getX()-this.pressedX),Math.abs(rect.getY()-this.pressedY));
//                    relation.setDragging(-1);
//                    relation.dragg(mouseX, mouseY, dx, dy);
//                    
//                    //si uno de los lados no esta multiseleccionado
//                    //se mueve la punta del relacionable que no se multiseleccionado
//                    if(!relationDistance.isBothRelacionable()){ 
//                        if(!relationDistance.isStarRSelected()){
//                            relation.actualizarRelacion(relation.getStartRelacionable()); 
//                        }else{
//                            relation.actualizarRelacion(relation.getEndRelacionable()); 
//                        }
//                    }
//
//                }else{
//
//                    //la relacion no esta multiseleccionada y una de las partes
//                    //tampoco lo esta. Por lo tanto se mueve la punta del relacionable
//                    if(relationDistance.isStarRSelected()){
//                            relation.actualizarRelacion(relation.getStartRelacionable()); 
//                    }else{
//                        relation.actualizarRelacion(relation.getEndRelacionable()); 
//                    }
//
//                }            
//            
//            }else{ 
//                ((CustomShape)seleccionable).move(dx, dy);
//                //customShape.move(dx , dy );
//                
//               // if(auxRectX==0){
//              //      dx=0;
//              //  }else{
//                   // dx = auxRectX   - minX;
//              //  }
//                
//               // if(auxRectY==0){
//               //     dy=0;
//               // }else{
//                   // dy = auxRectY   - minY;
//               // } 
//                    //todos los que herenden o sean multilinea seleccionable LLEVA ESTE MEODO
//                    //if(customShape instanceof SelMultiLine){
//                    //    ((SelMultiLine)customShape).moveAll(mouseX, mouseY, dx, dy);
//                    //}else{
//                    //RectangleDistance rectDistance =  mapRectanglesDistances.get(customShape.getId());
//                    //customShape.move(auxRectX,auxRectY, dx , dy );
//                    //}
//            }
//                 
//       } 
 
    }
    

    /**
     * 
     * @return 
     */ 
    public boolean usingSimulationProcess(){
        return simulation;
    }
    
    public void clean() {  
        //relationDistances.clear(); 
        draggCustomShape.close();
        draggCustomShape = null;
        container = null;
        relacionable = null;
    }

    public CustomShape getSimulationShape() {
        return draggCustomShape.getDraggShape();
    }

  
    /**
     * 
     * @param seleccionable
     * @param mouseX
     * @param mouseY 
     */
    private  void seekDraggShape(Seleccionable seleccionable, double mouseX, double mouseY) {
        
        draggCustomShape  = null;
        
        if ( seleccionable instanceof Rectangle.SelRectangle){
            
            draggCustomShape = draggMap.get(Rectangle.SelRectangle.class);

            
            if(draggCustomShape==null){
                draggCustomShape = new  RectangleDragg();
                draggMap.put(Rectangle.SelRectangle.class, draggCustomShape);
            } 
            
        }else if (seleccionable instanceof Line.SelLine){
        
            draggCustomShape = draggMap.get(Line.SelLine.class);
            
            if(draggCustomShape==null){
                draggCustomShape = new LineDragg();
                draggMap.put(Line.SelLine.class, draggCustomShape);
            }
            
        }else if (seleccionable instanceof MultiLine.SelMultiLine){
        
            draggCustomShape = draggMap.get(MultiLine.SelMultiLine.class);
            
            if(draggCustomShape==null){
                draggCustomShape = new MultiLineDragg();
                draggMap.put(MultiLine.SelMultiLine.class, draggCustomShape);
            }
            
        }else if (seleccionable instanceof Text.SelText){
        
            draggCustomShape = draggMap.get(Text.SelText.class);
            
            if(draggCustomShape==null){
                draggCustomShape = new TextDragg();
                draggMap.put(Text.SelText.class, draggCustomShape);
            }
            
        }
        
        draggCustomShape.setSelShape(seleccionable, mouseX, mouseY,simulation);
        
        draggCustomShape.setDraggProcess(this);

//                
//            }else{
//                draggCustomShape.setSelShape(seleccionable, mouseX, mouseY,simulation);
//            }            
//        
//        }else if (seleccionable instanceof MultiLine.McMultiLne){
//        
//            if(draggCustomShape==null){
//                draggCustomShape = new McMultiLineDragg();
//                draggMap.put(seleccionable.getClass(), draggCustomShape);
//            }
//            
//            if(simulation){
//                  
//                    MultiLine.McMultiLne s =(MultiLine.McMultiLne)seleccionable;
//                     
//                    MultiLine.McMultiLne simSelMultiLne = new MultiLine.McMultiLne( s.getLineForm());
//
//                    for (int i = 0; i < s.getLineList().size(); i++) {
//                        Line.CustomMcLine line = s.getLineAt(i);
//                        Line.CustomMcLine mcLine = new Line.CustomMcLine(line.getX1(), line.getY1(), line.getX2(), line.getY2(),line.getOrientation(),Color.GRAY);
//                        mcLine.setDragging(line.getDragging());
//                        simSelMultiLne.addLine(mcLine); 
//                        
//                    }
//                    
//                    simSelMultiLne.setDragging(s.getDragging());
//                    
//                    draggCustomShape.setSelShape(simSelMultiLne, mouseX, mouseY,simulation);
// 
//            }else{
//                draggCustomShape.setSelShape(seleccionable, mouseX, mouseY,simulation);
//            }            
//        

//            
//            if(simulation){
//                   

//
//                draggCustomShape.setSelShape(simSelMultiLine, mouseX, mouseY,simulation);                    
//                     
//            }else{
//                draggCustomShape.setSelShape(seleccionable, mouseX, mouseY,simulation);
//            }            
        
    //    }    
            
//        }else if (  object instanceof Line.SelLine){
//            
//            int dragging=((Line.SelLine)object).getDragging();
//            return new LineDragg(dragging, ((Line.SelLine)object));
//            
//        }else{
//            return null;
//        }
        
        //return null;
        
    }

     
    public Container getContainer(){
        return container;
    }

    
    public Relacionable getRelacionable(){
        return relacionable;
    }

    public Rectangle2D getContainerRectangle2D(){
    
        if(container!=null){
            return ((java.awt.geom.Rectangle2D)container).getBounds2D();
        }else if(relacionable!=null){
            return ((java.awt.geom.Rectangle2D)relacionable).getBounds2D();
        }else{
            return null;
        }
    }
    
    
    /**
     * -Verifica si se para en algun contenedor que acepte todas las figuras
     *  y que no forme parte de las figuras que lo contienen.
     *- En el caso del arrastre de una relacion
     *  .se asume que nunca se arrastra el cuerpo entero
     *  .si se esta arrastrando el primer o ultimo control de arrastre
     *   de la primera o ultima linea respectivamente, se verifica si
     *   se busca un nuevo contenedor de relacion
     *  .si no forma parte de los relacionables que tiene la relacion
     *  
     * @param x
     * @param y
     * @param listShapes
     * @param finishSel
     * @return 
     */
    public boolean encontrarContenedor(double x, double y, List<CustomShape> listShapes,
                                           final List<Seleccionable> finishSel){
      
        
        if(moveEntireShape){
            
            container = null;
            
            for (int i = listShapes.size(); i > 0 ; i--) {
                CustomShape shape = listShapes.get(i-1);
                if((shape instanceof Container) && (shape instanceof java.awt.Shape)){
                    Rectangle2D rectangle2D = ((java.awt.Shape)shape).getBounds2D();

                    //es un contenedor, no forma parte de los seleccionados y esta en las coordenadas
                    if( rectangle2D.contains(x, y)   && 
                            ( !(shape instanceof Seleccionable) || 
                              ( (shape instanceof Seleccionable) &&
                        !finishSel.contains((Seleccionable)shape))) ){

                        container = (Container)shape;

                        //verificar si alguno de sus hijos es contenedor y tiene las coordenadas
                        //y que no sean tampoco parte de los seleccionados
                        container =(Container) ((Container)shape).findByCoordAndPredicate(x, y, new Predicate() {

                            @Override
                            public boolean evaluate(Object o) {
                                return o instanceof Container && !finishSel.contains((Seleccionable)o);
                            }
                        });

                        //si ninguno de sus hijos esta en las coodenadas ni es contenedor
                        //se pone al padre encontrado
                        if(container==null){
                            container = (Container)shape;
                        }

                        break;
                    }
                }        
            }        


            //si existe un posible contenedor
            //-todos los elementos vienen del mismo padre o de ningun padre
            //-que el padre no sea el mismo contenedor encontrado como futuro padre
            //- sean aceptados como hijos de este contenedor encontrado
            if(container != null){

                boolean firstElement = true;
                Container allSameParent =null;//mismo padre para todos
                for (Seleccionable seleccionable : finishSel) {

                    Container parent = ((CustomShape) seleccionable).getParent();

                    //todo bien si es nulo 
                    //o si no lo es, no es igual al contenedor encontrado
                    if(firstElement){ 
                        if(parent!=null && parent.equals(container)){
                            container=null;
                            break;
                        }else{
                            allSameParent = parent;
                        }
                        firstElement = false;
                    }else{
                        //todo bien si los dos son nulos,
                        //o si ninguno de los dos son nulos y no son iguales
                        if( !( (allSameParent==null && parent==null ) ||
                                allSameParent!=null && parent !=null && parent.equals(allSameParent))){
                            container=null;
                            break;
                        }

                    }    

                    if( !container.accept1(((CustomShape)seleccionable))){
                       container = null;
                       break; 
                    }  
                }

            }
            
        
        }else{
            relacionable = null;
            //arrastre de una relacion 
            
            //un solo elemento el que se mueve
            //es una relacion
            //el indice es el primero y de la priemra linea el primer control
            //e lindice es el ultimo y de la ultima linea el ultimo control
            int primero = -1; //-1 ninguno, 0-inicial, 1-final
            if(finishSel.size()==1 && finishSel.get(0) instanceof MultiLineRelation  ){
                
                
                if(((MultiLineRelation)finishSel.get(0)).getDragging()==0 && 
                    ((MultiLineRelation)finishSel.get(0)).getFirstLine().getDragging()==1){
                    primero=0;
                }
                
                if(((MultiLineRelation)finishSel.get(0)).getDragging()==((MultiLineRelation)finishSel.get(0)).getLineCount()-1 && 
                        ((MultiLineRelation)finishSel.get(0)).getLastLine().getDragging()==2){
                    primero=1;
                }
                
                if(primero!=-1){
                    //buscando posible relacionable para conectarse
                    for (int i = listShapes.size(); i > 0 ; i--) {
                        CustomShape shape = listShapes.get(i-1);
                        CustomShape shapeRela = null;
                        //es relacionable o tiene hijos relacionables
                        //si se esta moviendo la linea inicial, el shape no puede ser igual al primero de la relacion
                        //si se esta moviendo la lliena final, el shape no puede ser igual al ultimo de la relacion. 
                        if(shape instanceof Relacionable){
                            shapeRela = shape;
                        }else if(shape instanceof Container){
                            // es contenedor, buscar hijos relacionables
                            shapeRela = (CustomShape)((Container)shape).findByCoordAndPredicate(x, y, new Predicate() {

                                @Override
                                public boolean evaluate(Object o) {
                                    return o instanceof Relacionable;
                                }
                            });
                        }
                        if((shapeRela instanceof java.awt.Shape)
                                && !(
                                    (primero==0 && shapeRela.equals(((Relation)finishSel.get(0)).getStartRelacionable()))
                                || (primero==1 && shapeRela.equals(((Relation)finishSel.get(0)).getEndRelacionable()))
                                    )
                                ){

                            Rectangle2D rectangle2D = ((java.awt.Shape)shapeRela).getBounds2D();
                            //coniene las coordenadas y acepta la relacin
                            if( rectangle2D.contains(x, y) &&  ((Relacionable)shapeRela).acceptRelation(finishSel.get(0).getClass())){
                               relacionable = (Relacionable)shapeRela;
                               break;
                            }
                        }
                    }
                }
                
            }
            
        
        }
        
        return container!=null || relacionable!=null;
     
    }

    /**
     * Busca la informacion de la relacion en el listado para el proceso
     * de finalizacion de movimiento multiple
     */
    private RelationDistance getShapeByIdentifier(List<RelationDistance> relationDistances,final  String  id) {
         
        RelationDistance relationDistance = (RelationDistance)CollectionUtils.find(relationDistances, new Predicate() {

            @Override
            public boolean evaluate(Object relationDistance) {
                return ((RelationDistance)relationDistance).getId().equals(id);
            }
        });
         
         return relationDistance;
    }

    /**
     * meotdo que averigua si el objeto esta contenido en alguno de la lisa
     * @param seleccionables
     * @param relacionableOtro
     * @return 
     */
    private boolean isContained(List<Seleccionable> seleccionables, final String id) {
        boolean contiene  = false;
        if(seleccionables!=null){
            
            Predicate predicateById = new Predicate() {

                @Override
                public boolean evaluate(Object o) {
                   return ((CustomShape)o).getId().equals(id);
                }
            };
            
            for (int i = 0; i < seleccionables.size(); i++) {
                Seleccionable seleccionable = seleccionables.get(i);
                if(seleccionable instanceof Container){
                    CustomShape customShape = ((Container)seleccionable).findByPredicate(predicateById);
                    if(customShape!=null){
                        contiene = true;
                        break;
                    }
                }
            }
        }
        
        return contiene;
    }

    /**
     * busca todas las relaciones del relacionable y si es un contenedor
     * de todos sus hijos tambien
     * @param relacionable1
     * @return 
    
    private List<Relation> _getAllRelation(Relacionable relacionable1) {
        
        List<Relation> relacionables = new ArrayList<Relation>();
        
        for (Relation relation : relacionable1.listRelationReferences()) {
            relacionables.add(relation);
        }
        
        if(relacionable1 instanceof Container){
            for (int i = 0; i < ((Container)relacionable1).getContainedShapes().size(); i++) {
                ContainedShape containedShape = ((Container)relacionable1).getContainedShapes().get(i);
                if(containedShape.getCustomShape() instanceof Relacionable){ 
                    relacionables.addAll(_getAllRelation((Relacionable) containedShape.getCustomShape()));
                }
            }            
        }
        
        return relacionables;
    }
     */
    private void _moveRelations(List<Seleccionable> seleccionables) {
        //2-Por cada relacion que tenga averiguar si la otra parte
        //  de la relacion tambien esta seleccionada
        //  - Existe la otra parte, dejar la relacion para el final
        //    haciendo dragg sobre ella
        //  - No existe la otra parte, actualizar la relacion
        //    con su metodo actualizarRelacion
        listRelationToDragg.clear();
        mapActualizarRelacion.clear();
        boolean includeToDragg = true;
        //si es seleccion simple, no es un listado
        //y no se mueve por el dragging 4 las relaciones completas de sus hijos no se
        //van a tomar en cuenta
        if(seleccionables.size()==1 && !(seleccionables.get(0) instanceof ListRectangle) 
                && ((Seleccionable)seleccionables.get(0)).getDragging()!=4){
                includeToDragg = false;
        }        
        
        for (int i = 0; i < seleccionables.size(); i++) {
            Seleccionable seleccionable =  seleccionables.get(i);        
        
            if(seleccionable instanceof Relacionable){
                Relacionable relacionable1 = (Relacionable) seleccionable;
                _fillRelationInfo(relacionable1,seleccionables,includeToDragg);  
            }
        }
    }
    
    public void processMoveRelation( double dx, double dy){
    
    
        for (Iterator<Relacionable> it = mapActualizarRelacion.keySet().iterator(); it.hasNext();) {
            Relacionable relacionable1 = it.next();
            List<Relation> relaciones = mapActualizarRelacion.get(relacionable1);
            for (int i = 0; i < relaciones.size(); i++) {
                Relation relation = relaciones.get(i);
                relation.actualizarRelacion(relacionable1); 
            } 
        }
        
        for (int i = 0; i < listRelationToDragg.size(); i++) {
            Relation relation = listRelationToDragg.get(i); 
            if(relation.isRecusive()){
                relation.actualizarRelacion(relation.getStartRelacionable());
            }else{
                ((CustomShape)relation).move(dx, dy);
            }
        }        
    
    }
    

//    public void _moveRelations(Seleccionable seleccionable, List<Relation> listRelationToDragg,
//                                    List<Seleccionable> seleccionables) {
//        //2-Por cada relacion que tenga averiguar si la otra parte
//        //  de la relacion tambien esta seleccionada
//        //  - Existe la otra parte, dejar la relacion para el final
//        //    haciendo dragg sobre ella
//        //  - No existe la otra parte, actualizar la relacion
//        //    con su metodo actualizarRelacion
//        if(seleccionable instanceof Relacionable){
//            Relacionable relacionable1 = (Relacionable) seleccionable;
//
//            //buscar sus relaciones y las de sus hijos
//            //luego, averiguar por cada relacion si la otra parte forma
//            //parte de algun relacionable a mover 
//            List<Relation> listAllRelations = _getAllRelation(relacionable1);
//            for (Relation relation : listAllRelations) {
//                Relacionable relacionableOtro = null; 
//                if(!listRelationToDragg.contains(relation)){
//                    //buscar el otro lado de la relacion
//                    if(relation.getStartRelacionable().equals(relacionable1)){
//                        relacionableOtro = relation.getEndRelacionable();
//                    }else{
//                        relacionableOtro = relation.getStartRelacionable();
//                    }
//                    //si el otro lado forma parte de la seleccion multiple
//                    //o es hijo de alguno que lo contenga
//                    if(seleccionables.contains((Seleccionable)relacionableOtro) 
//                            || isContained(seleccionables,((CustomShape)relacionableOtro).getId()) ){
//                        //se guarda para hacer dragg al final
//                        listRelationToDragg.add(relation);
//                    }else{
//                        //actualizar la relacion
//                        relation.actualizarRelacion(relacionable1);
//                    }
//                }
//            }
//        }
//    }

    /**
     * 
     * @param relacionable1
     * @param seleccionables 
     */
    private void _fillRelationInfo(Relacionable relacionable1, List<Seleccionable> seleccionables, boolean includeToDragg) {
        
        for (Relation relation : relacionable1.listRelationReferences()) {
            Relacionable relacionableOtro = null; 
            if(!listRelationToDragg.contains(relation)){
                //buscar el otro lado de la relacion
                if(relation.getStartRelacionable().equals(relacionable1)){
                    relacionableOtro = relation.getEndRelacionable();
                }else{
                    relacionableOtro = relation.getStartRelacionable();
                }
               
                
                //si el otro lado forma parte de la seleccion multiple
                //o es hijo de alguno que lo contenga
                if(seleccionables.contains((Seleccionable)relacionableOtro) 
                        || isContained(seleccionables,((CustomShape)relacionableOtro).getId()) ){
                    //se guarda para hacer dragg al final
                    if(includeToDragg){
                        listRelationToDragg.add(relation);
                    }
                }else{
                    //actualizar la relacion
                    if(!mapActualizarRelacion.containsKey(relacionable1)){
                        mapActualizarRelacion.put(relacionable1, new ArrayList<Relation>());
                    }
                    mapActualizarRelacion.get(relacionable1).add(relation); 
                }
            }
        }
        
        if(relacionable1 instanceof Container){

            for (ContainedShape containedShape : ((Container)relacionable1).getContainedShapes()) {
                if(containedShape.getCustomShape() instanceof Relacionable){
                    _fillRelationInfo((Relacionable)containedShape.getCustomShape(), seleccionables, includeToDragg);
                }
            }
        }
    }

    /**
     * Se llama desde el DefaultDrawingHandlerPanel despues de finalizar
     *   el arrastre para ajustar las relaciones nuevamente, porque los contenedores
     *   pueden ajustar a sus hijos y puede ser que uno de estos hijos  tenga
     *   una relacion
     * Si es una sola figura y
     */
    public void ajusteFinaldeRelaciones( ) {
        for (Iterator<Relacionable> it = mapActualizarRelacion.keySet().iterator(); it.hasNext();) {
            Relacionable relacionable1 = it.next();
            List<Relation> relaciones = mapActualizarRelacion.get(relacionable1);
            for (int i = 0; i < relaciones.size(); i++) {
                Relation relation = relaciones.get(i);
                relation.actualizarRelacion(relacionable1);
                relation.process();
            }   
        }
        
    }
    
    
    /**
     * 
     * @param container 
     */
    public void updateChildRelations(Container container) {
        
        if(container instanceof Relacionable){
            for (int i = 0; i < container.getContainedShapes().size(); i++) {
                ContainedShape containedShape = container.getContainedShapes().get(i);
                if(containedShape.getCustomShape() instanceof Relacionable){
                    Relacionable relacionable1 = (Relacionable) containedShape.getCustomShape();
                    for (int j = 0; j < relacionable1.listRelationReferences().size(); j++) {
                        Relation relation = relacionable1.listRelationReferences().get(j);
                        relation.actualizarRelacion(relacionable1);
                    }
                    if(containedShape.getCustomShape() instanceof Container){
                        updateChildRelations((Container)containedShape.getCustomShape());
                    }
                }
            }
        
        }
    }

    /**
      *operacion adicional por si la figura necesita algun procesamiento
      *adicional cdo termina de moverse
     * @param seleccionables 
     */
    private void processLastCustomMove(List<Seleccionable> seleccionables) {
        
        if(seleccionables!=null){
            for (int i = 0; i < seleccionables.size(); i++) {
                Object object = seleccionables.get(i);
                if(object instanceof LastCustomMove){
                    ((LastCustomMove)object).process();
                }
            }
        }
    }

    
    public String getContainerId() 
    {
        if(container !=null )
        {
            return ((CustomShape)container).getId();
        }else if(relacionable != null )
        {
            return ((CustomShape)relacionable).getId();
        }else 
        {
            return null;
        }
    }
    
    
    /**
     * 
     */
    public class RelationDistance  {
        
        private String id;
        
        private boolean multiSelected;
        
        List<LineDistance> lineDistances;

        private Relation relation;
         
        private boolean starRSelected;
        private boolean endRSelected;
         
         
        
        public RelationDistance(String id  ) {
            this.id = id; 
            lineDistances = new ArrayList<>();
            this.multiSelected = false; 
            this.starRSelected = false;
            this.endRSelected = false;
        }        
        
        public void addLineDistance(LineDistance lineDistance){
            lineDistances.add(lineDistance);
        }        
 

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public List<LineDistance> getLineDistances() {
            return lineDistances;
        }

        public void setLineDistances(List<LineDistance> lineDistances) {
            this.lineDistances = lineDistances;
        }

        public Relation getRelation() {
            return relation;
        }

        public void setRelation(Relation relation) {
            this.relation = relation;
        }

        public boolean isMultiSelected() {
            return multiSelected;
        }

        public void setMultiSelected(boolean multiSelected) {
            this.multiSelected = multiSelected;
        }

        public boolean isBothRelacionable() {
            return isStarRSelected() && isEndRSelected();
        } 

        public void setStarRSelected(boolean starRSelected) {
            this.starRSelected = starRSelected;
        }

        public void setEndRSelected(boolean endRSelected) {
            this.endRSelected = endRSelected;
        }

        public boolean isEndRSelected() {
            return endRSelected;
        }

        public boolean isStarRSelected() {
            return starRSelected;
        }

        
        
    }    
    
    public class LineDistance  {
        
        private String id; 
        
        private Distance start;
        private Distance end;
        
        private Distance oval;
        
        public LineDistance(String id, Distance start,Distance end) {
            this.id = id;
            this.start = start;
            this.end = end;
            oval=null;
        }

        public Distance getEnd() {
            return end;
        }

        public void setEnd(Distance end) {
            this.end = end;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Distance getStart() {
            return start;
        }

        public void setStart(Distance start) {
            this.start = start;
        }

        public Distance getOval() {
            return oval;
        }

        public void setOval(Distance oval) {
            this.oval = oval;
        }
        
        
        
    }      
    
   public class  Distance{
       
       
       private double dx;
       private double dy;

        public Distance(  double dx, double dy) { 
            this.dx = dx;
            this.dy = dy;
        }

        public double getDx() {
            return dx;
        }

        public void setDx(double dx) {
            this.dx = dx;
        }

        public double getDy() {
            return dy;
        }

        public void setDy(double dy) {
            this.dy = dy;
        }

  
       
   
   }
    
    
}
