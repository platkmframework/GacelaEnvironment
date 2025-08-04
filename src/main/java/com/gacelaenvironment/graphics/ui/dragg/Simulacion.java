/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.dragg;

import com.gacelaenvironment.graphics.geom.bean.Position;
import com.gacelaenvironment.graphics.geom.ifaces.AssociatedParent;
import com.gacelaenvironment.graphics.geom.ifaces.Container; 
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable; 
import com.gacelaenvironment.undoredo.UndoRedoable;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

/**
 * Usando en la simulacion de movimientos
 * Guarda una figura real para simular los movimientos.
 * La figura real no se guarda en el listado de figuras
 * y si la figura simulacion. Esto logra que la figura
 * real se muestre en el panel gracias a la de simulacion
 * que si esta en el listado,pero que no va a ser captada
 * por ningula operacion porque no hereda de ninguan interface
 * ni figura geometrica de java
 * @author Eduardo IT
 * Created on 31-ago-2013, 3:49:05
 */
public class Simulacion implements Seleccionable, CustomShape,SimulacionI{

    protected Seleccionable simShape;
    
    private long order =900000000;

    public Simulacion(Seleccionable shape) {
        this.simShape = shape;
    }
    
    
    public String getId() {
        return "";
    }

    public void draw(Graphics2D g) {
        ((CustomShape)simShape).draw(g);
    }

    public boolean isVisible() {
        return true;
    }

    public void dragg(double mouseX, double mouseY, double dx, double dy) { 
        simShape.dragg(mouseX, mouseY, dx, dy);
    }

    public Rectangle2D getBounds2D() {
        return ((CustomShape)simShape).getBounds2D();
    }

    public void release() {
        simShape = null;
    }

    public Seleccionable getSimShape() {
        return simShape;
    }

    public void notifySelected() {
        
    }

    public void notifyLostSelected() {
       
    }

    public int getMoveControlCursor(double x, double y) {
       return 0;
    }

    public boolean isMoveEntireShape() {
        return true;
    }
        
    public void resetDragging() { 
    }

    public int getDragging() {
       return 0;
    }

    public void setDragging(int d) { 
    }

    public boolean find(double mouseX, double mouseY) {
        return false;
    }

    public Color getBackGroundColor() {
        return null;
    }

    public void setBackGroundColor(Color backGroundColor) { 
    }

    public Color getLineColor() { 
        return null;
    }

    public BasicStroke getStroke() { 
        return null;
    }

    public void setStroke(BasicStroke stroke) { 
    }

    public void setLineColor(Color borderColor) { 
    }

    public void setVisible(boolean visible) { 
    }

    public void move(double dx, double dy) { 
    }

    public void moveTo(double x, double y) { 
    }

    public void setParent(Container customShape) { 
    }

    public Container getParent() {
      return null;
    }

    public Object removeNotify() { 
        return null;
    }

    
    @Override
    public long getOrder() {
        return order;
    }
    
    @Override
    public void setOrder(long order){
        this.order = order;
    }


    public void setWidth(double w) {
    
    }

    public void setHeight(double height) {
    
    }

    public void setId(String id) { 
    }

    @Override
    public CustomShape clone() { 
        return null;
    }

    public CustomShape mirror() { 
        return null;
    }

    public Position getPosition() { 
        return null;
    }

    public void setPosition(Position position) { 
    }

    public void setUndoRedoable(UndoRedoable undoRedoable) { 
    }

    public UndoRedoable getUndoRedoable() { 
        return null;
    }

    public double getMinWidth() {
       return 0;
    }

    public String getType() {
        return null;
    }

    @Override
    public void setParentPanel(JPanel parentPanel) { 
    }

    @Override
    public JPanel getParentPanel() {
        return null;
    }

    @Override
    public Point getContainsPointDist() {
       return null;
    }

    @Override
    public Font getFont() {
        return null;
    }

    @Override
    public void setFont(Font font) { 
    }

    @Override
    public Color getFontColor() { 
        return null;
    }

    @Override
    public void setFontColor(Color fontColor) { 
    }

    @Override
    public AssociatedParent getAssociatedParent() {
        return null;
    }

    @Override
    public void setAssociatedParent(AssociatedParent associatedParent) { 
    }

    @Override
    public void moveNotify(Container parent) {
    }

    @Override
    public boolean draggEnabled() {
        return true;
    }

    @Override
    public String getName() {
        return "";
    }

   
    
     
    
}
