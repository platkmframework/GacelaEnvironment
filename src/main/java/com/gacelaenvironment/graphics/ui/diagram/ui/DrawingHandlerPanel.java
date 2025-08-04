/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.ui.diagram.ui;
  
import com.gacelaenvironment.graphics.ui.diagram.DrawingViewerPanel;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Tiene la informacion de los elementos que se
 * pueden crear en el drawingpanel basico
 * @author Eduardo IT
 */
public interface DrawingHandlerPanel {
    
   
    
    public final Color DEFAULT_BACKGROUND_COLOR = new Color(230, 233, 254);
    
    public final Color DEFAULT_LINE_COLOR = Color.BLACK;

    public final BasicStroke MOVE_STROKE = new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    
    public static final BasicStroke DEFAULT_STROKE = new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    
    float []dash={10f,5.0f};
    
    public static final BasicStroke LINEA_DISCONTINUA_STROKE =  new BasicStroke(
      1.4f,                       // grosor: 10 píxels
      BasicStroke.CAP_BUTT,      // terminación: recta
      BasicStroke.JOIN_ROUND,    // unión: redondeada
      1f,                        // ángulo: 1 grado
      new float[] {10, 5}, // línea de 10, 5 blancos, línea de 5, 5 blancos
      2                          // fase
    );
    
    
    public static final int POINTER_OPTION    = 1;
    
    public static final int CREATE_RECTANGLE  = 2;    
    
    public static final int CREATE_LINE       = 3;
    
    public static final int CREATE_MULTI_LINE = 4;
    
    public static final int CREATE_ELIPSE     = 5;
    
    public static final int CREATE_ROMBO = 6;
    
    public static final int CREATE_ARCO  = 7;
    
    public static final int CREATE_CURVA_CUBICA   = 8;
    
    public static final int CREATE_CURVA_CUADRADA = 9;
    
    public static final int CREATE_TEXTO = 10;
    
    public static final int CREATE_RECTANGLE_SELECTED = 11;
    
    public static final int CREATE_RECTANGLE_MOVE_CONTROLS = 12;
    
    public static final int CREATE_RECTANGLE_CONTAINER_CONTROLS = 13;

    public static final int CREATE_RECTANGLE_LIST = 14;
    
    public static final int CREATE_MULTI_LINE_SELECTED = 15;
    
    public static final int CREATE_LINEA_SELECTED = 16;
    
    public static final int CREATE_LINE_MOVE_CONTROLS = 17;
    
    public static final int CREATE_MULTI_LINE_MOVE_CONTROLS = 18;
    
    public static final int CREATE_RECTANGLE_SEL_RELACIONABLE = 19;
    
    public static final int CREATE_RELACION = 20;
    
    public static final int CREATE_RECTANGLE_MC_RELACIONABLE = 21;
    
    public static final int CREATE_TEXTO_SELECTED = 22;
    
    public static int CREATE_IMAGE = 23;
     
  
    public void setZoomPercentage(int zoomPercentage);
    
    public void setCurrentOption(int POINTER_OPTION);
 

    public String getNombreFiguraSennalada();

    public void mousePressed(MouseEvent e);

    public void mouseReleased(MouseEvent e);

    public void mouseDragged(MouseEvent e);

    public void mouseMoved(MouseEvent e);

    public void mouseEntered(MouseEvent e);

    public void keyPressed(KeyEvent e);

    public void cleanAll();

    public void setLineType(int parseInt);

    public List<CustomShape> getListShapes();

    public List<Seleccionable> getListSelectedShapes();
    
    public void setUsingDraggSimulation(boolean s);
    
    public void setDrawingViewerPanel(DrawingViewerPanel drawingViewerPanel);
    
    public boolean isAnyElementSelected();
    
    void createShapesByTranferAction(double x, double y, List<String> modelObject);

    public boolean allowsTranferShapeById(String id);
    
    public void repaintAll(CustomShape shape);

    /**
     * 
     * @param parentModelId
     */
    public void updateShapeByModelId(String parentModelId);

    /**
     * 
     * @param deletedShapes
     * @param listObjectConfigInfo 
     */
    public void undoRedoDelete(List<CustomShape> deletedShapes, List<ObjectConfigInfo> listObjectConfigInfo);
    
}
