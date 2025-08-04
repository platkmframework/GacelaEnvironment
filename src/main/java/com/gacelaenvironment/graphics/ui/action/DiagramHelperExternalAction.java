/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.graphics.ui.action;
 
import com.gacelaenvironment.graphics.ui.diagram.DiagramDrawingPanelI; 
import com.gacelaenvironment.model.handler.ModelInfoHandler;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.project.DatabaseConnection;
import com.gacelaenvironment.project.vo.DatabaseConnectionVO;
import com.gacelaenvironment.utils.CustomExternalParamAction;
import com.gacelaenvironment.utils.CustomReturnAction;
import com.gacelaenvironment.utils.Element;
import com.gacelaenvironment.utils.ExternalReturnAction;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.JTree;


/**
 *
 * @author Eduardo IT
 */
public abstract class DiagramHelperExternalAction 
{
 
    
    JFrame jFrame;
    JComboBox tbCmbZoomPorciento; 
    
    protected Map<String,JTree> mapJTree;
     
    javax.swing.JTabbedPane tab;
    
    public DiagramHelperExternalAction(JFrame jFrame, JComboBox tbCmbZoomPorciento,Map<String,JTree> mapJTree, javax.swing.JTabbedPane tab ) 
    {
        this.jFrame = jFrame;
        this.tbCmbZoomPorciento = tbCmbZoomPorciento; 
        this.mapJTree = mapJTree; 
        this.tab = tab;
    }
     
 
    public JFrame getjFrame() {
        return jFrame;
    }

    public void setjFrame(JFrame jFrame) {
        this.jFrame = jFrame;
    }

    public Map<String, JTree> getMapJTree() {
        return mapJTree;
    }

    public void setMapJTree(Map<String, JTree> mapJTree) {
        this.mapJTree = mapJTree;
    }
    
    JFrame getJFrame() {
      return jFrame;
    }

    JComboBox getTbCmbZoomPorciento() {
        return tbCmbZoomPorciento;
    }    

    public JTabbedPane getTab() {
        return tab;
    }

    public void setTab(JTabbedPane tab) {
        this.tab = tab;
    }
    

    public abstract void addDiagramDrawingPanel(DiagramDrawingPanelI diagramDrawingPanelI);
     
    public abstract void actualizarMenuDiagrama();

    public abstract void updateTitleDiagramPanelTab(String id, String name);    

    public abstract boolean isDiagramOpened(String id);

    public abstract void processRemove();

    public abstract void openProject(String strIndex, String fileNameRecent);

    public abstract ModelInfoHandlerI getModelInfoHandler();
         
    public abstract  ExternalReturnAction<DatabaseConnection> getCustomDataBaseConnection();

    public abstract CustomExternalParamAction getAddEditorPanelAction();
      
    public abstract CustomReturnAction<String, List<Element>> getTableSearchAction();
    
    
}
