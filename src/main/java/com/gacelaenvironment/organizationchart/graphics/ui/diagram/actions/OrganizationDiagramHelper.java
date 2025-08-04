/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.organizationchart.graphics.ui.diagram.actions;
 
import com.gacelaenvironment.graphics.ui.action.BasicDiagramHelper;
import com.gacelaenvironment.graphics.ui.action.DiagramHelperExternalAction;  
import com.gacelaenvironment.model.OrganizationChartDiagramPandelSeparator;
import com.gacelaenvironment.model.OrganizationChartDiagramPanel;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.model.tree.xml.TreeEvenManagerMappingHandler;
import com.gacelaenvironment.model.vo.BpmDiagramPanelVO;
import com.gacelaenvironment.model.vo.OrganizationChartDiagramPanelVO;
import com.gacelaenvironment.organizationchart.graphics.ui.diagram.OrganizationChartDiagramDrawingPanel;
import com.gacelaenvironment.undoredo.CustomUndoRedoManager; 
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.tree.TreePath;

/**
 *
 * @author Eduardo IT
 */
public class OrganizationDiagramHelper extends BasicDiagramHelper{
 
    private static OrganizationDiagramHelper activityDiagramHelper;
       
    private OrganizationDiagramHelper()
    {
        addClassName(OrganizationChartDiagramPanel.class.getSimpleName());
        addClassName(OrganizationChartDiagramPandelSeparator.class.getSimpleName()); 
    }
    
    
    public static OrganizationDiagramHelper instance()
    {
        if(activityDiagramHelper==null)
        {
            activityDiagramHelper = new OrganizationDiagramHelper();
        }
        return activityDiagramHelper;
    }
    
    public void updateOrgChartDiagram(){
    
        //PLUGIN
        
               
            TreePath path = basicDiagramTree.getSelectionPath();
            GacelaMutableTreeNode dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();
             OrganizationChartDiagramPanelVO diagramPanel = (OrganizationChartDiagramPanelVO) diagramExternalAction.getModelInfoHandler().getObjectVO(dmtn.getModelId());

            List checkList = new ArrayList();// GacelaEnvModelInfoHelper.instance().getDiagramPanelByParentId(packageId);

            boolean ok = openDiagramDialogOrgChart(diagramExternalAction.getjFrame(), diagramExternalAction.getModelInfoHandler(),diagramPanel, false, checkList);
            if (ok) {

                diagramExternalAction.getModelInfoHandler().update(diagramPanel);

                if (diagramPanel.isOpened()) {
                    diagramExternalAction.updateTitleDiagramPanelTab(diagramPanel.getId(), diagramPanel.getName());
                }

            } 
    }    
    
    
    public boolean openDiagramDialogOrgChart(Frame frame,ModelInfoHandlerI modelInfoHelper, OrganizationChartDiagramPanelVO bpmDiagramPanelVO, boolean b, List checkList) {
        
        
         return true;
        
    }


    @Override
    public void init(DiagramHelperExternalAction diagramExternalAction) {
        this.diagramExternalAction = diagramExternalAction;
        treeMenuOptions = new OrganizationTreeMenuOptions(); 
        this.basicDiagramTree = diagramExternalAction.getMapJTree().get(TreeEvenManagerMappingHandler.C_GACELA_DIAGRAM_TREE);        
    }
         
    /**
     * 
     * @param gacelaMutableTreeNode PUEDE SER NULL
     * @param className
     * @param elementId 
     */
    @Override
    public void _openElement(GacelaMutableTreeNode gacelaMutableTreeNode,String className, String elementId)
    {
                      
        if (OrganizationChartDiagramPanel.class.getSimpleName().equals(className)) 
        {
            if(!diagramExternalAction.isDiagramOpened(elementId))
            {
                Object modelObject = diagramExternalAction.getModelInfoHandler().getModelObjectById(elementId);
                ReflectionUtil.invoqueMethdod(modelObject, "setOpened", new Object[]{Boolean.TRUE}); 
                
                OrganizationChartDiagramDrawingPanel diagramDrawingPanel = new OrganizationChartDiagramDrawingPanel((OrganizationChartDiagramPanel)modelObject, diagramExternalAction.getModelInfoHandler(), customUndoRedoManager);
                diagramExternalAction.addDiagramDrawingPanel(diagramDrawingPanel);
                diagramExternalAction.actualizarMenuDiagrama(); 
            } 
        }    
    }

    public void createOrgChartDiagram() { 
    
        //PLUGIN  
        TreePath path = basicDiagramTree.getSelectionPath();
        GacelaMutableTreeNode dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();

        List<BpmDiagramPanelVO> checkList = null;

        OrganizationChartDiagramPanelVO organizationChartDiagramPanelVO = new OrganizationChartDiagramPanelVO();
        organizationChartDiagramPanelVO.setName("Title " + newDiagramCount++);

        boolean ok = openDiagramDialogOrgChart(diagramExternalAction.getjFrame(), diagramExternalAction.getModelInfoHandler(),organizationChartDiagramPanelVO, true, checkList);

        if (ok) {

            organizationChartDiagramPanelVO.setParentId(getModelParentId(dmtn));
            organizationChartDiagramPanelVO.setOpened(true);
            diagramExternalAction.getModelInfoHandler().insert( organizationChartDiagramPanelVO.getParentId(),organizationChartDiagramPanelVO);

            OrganizationChartDiagramPanel organizationChartDiagramPanel = (OrganizationChartDiagramPanel)diagramExternalAction.getModelInfoHandler().getModelObjectById(organizationChartDiagramPanelVO.getId());
            organizationChartDiagramPanelVO.setZoom("100");
            ReflectionUtil.invoqueMethdod(organizationChartDiagramPanel, "setOpened", new Object[]{Boolean.TRUE}); 
                
            OrganizationChartDiagramDrawingPanel diagramDrawingPanel = new OrganizationChartDiagramDrawingPanel(organizationChartDiagramPanel, diagramExternalAction.getModelInfoHandler(), customUndoRedoManager);
            diagramExternalAction.addDiagramDrawingPanel(diagramDrawingPanel);
            diagramExternalAction.actualizarMenuDiagrama();             
 
            insertUndoRedoCreateElement(organizationChartDiagramPanel,organizationChartDiagramPanelVO.getParentId(), organizationChartDiagramPanelVO.getId()); 

            
        }      
     
    }
 



}
