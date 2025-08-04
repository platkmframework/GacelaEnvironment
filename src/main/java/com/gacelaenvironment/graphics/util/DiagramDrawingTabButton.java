/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.util;
 
import com.gacelaenvironment.graphics.ui.diagram.DiagramDrawingPanelI;
import javax.swing.JTabbedPane;

/**
 *
 * @author Eduardo IT
 * @param <E>
 */
public class DiagramDrawingTabButton<E> extends ButtonTabComponent<E>{

    
     private javax.swing.JTabbedPane tbPnlArchitecture;
     
      
    public DiagramDrawingTabButton(JTabbedPane pane, String pdiagramPanelId,
                        DiagramDrawingPanelI pclassDiagramDrawingPanel) {
        super(pane, pdiagramPanelId);
        this.diagramDrawingPanel = pclassDiagramDrawingPanel;
    }

    @Override
    public void actualizarFiguraPorIdModelo(String modelClassId) {
//        diagramDrawingPanel.actualizarFiguraPorIdModelo(modelClassId);
    }

    @Override
    public void refreshPanel() {
        closePanel();
    }

    @Override
    public void removeShapes() {
        
    }

    @Override
    public void accionClosePanel(int i) {
        super.accionClosePanel(i);
        if(diagramDrawingPanel.getDrawingViewerPanel()!=null){
            diagramDrawingPanel.getDrawingViewerPanel().clean();
        }
    }
    
    

    @Override
    public void closePanel() {
        
    }

    @Override
    protected void refrescarVisor() {
        diagramDrawingPanel.refrescarVisor();
    }

    public DiagramDrawingPanelI getDiagramDrawingPanel() {
        return diagramDrawingPanel;
    }
    
     
   
    
}
