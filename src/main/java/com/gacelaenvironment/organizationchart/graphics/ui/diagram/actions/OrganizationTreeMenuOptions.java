/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.organizationchart.graphics.ui.diagram.actions;

import com.gacelaenvironment.graphics.ui.action.BasicTreeMenuOptions; 
import com.gacelaenvironment.model.OrganizationChartDiagramPandelSeparator;
import com.gacelaenvironment.model.OrganizationChartDiagramPanel;
import com.gacelaenvironment.utils.desktop.EditEventManagerI;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;


/**
 *
 * @author Eduardo IT
 */
public class OrganizationTreeMenuOptions extends BasicTreeMenuOptions
{ 
     
    
    public static final String C_NEW_ORGANIZATION_CHART_DIAGRAM = "NEW_ORGANIZATION_CHART_DIAGRAM"; 
    
    public static final String C_UPDATE_ORGANIZATION_CHART_DIAGRAM  = "UPDATE_ORGANIZATION_CHART_DIAGRAM";
    
    public static final  String C_OPEN_ORGANIZATION_CHART_DIAGRAM = "OPEN_ORGANIZATION_CHART_DIAGRAM";
    
    private JPopupMenu popupOrganizationChartDiagramPanel;
    
    JPopupMenu popupOrgChartDiagramPanelSeparator    = null;

    public OrganizationTreeMenuOptions() {
       super(new OrganizationTreeActionListener());
    }
    
     
    
    @Override
    protected JPopupMenu _getPopuMenu(GacelaMutableTreeNode gacelaMutableTreeNode, EditEventManagerI eventManager) {
         
        
        JPopupMenu jPopupMenu = null;
        
        if (OrganizationChartDiagramPandelSeparator.class.getSimpleName().equals(gacelaMutableTreeNode.getModelClassName())) {
                
                //show the menu, offsetting from the mouse click slightly
                jPopupMenu = getOrganizationChartDiagramPandelSeparator(actionListener, eventManager) ;

        }else if (OrganizationChartDiagramPanel.class.getSimpleName().equals(gacelaMutableTreeNode.getModelClassName())) {
                //show the menu, offsetting from the mouse click slightly
                jPopupMenu = getOrganizationChartDiagramPanel(actionListener, eventManager);

        }         

        return jPopupMenu;
        
    }

    
    private JPopupMenu getOrganizationChartDiagramPandelSeparator(ActionListener actionListener, EditEventManagerI eventManager) {
        
        if(popupOrgChartDiagramPanelSeparator == null){
            
            popupOrgChartDiagramPanelSeparator = new JPopupMenu();
         
            javax.swing.JMenu smNew = new  javax.swing.JMenu(messageGlobalBundle.getString("mnNuevo"));

            JMenuItem mi = new JMenuItem(messageGlobalBundle.getString("mnPackage"));
            mi.addActionListener(actionListener);
            mi.setActionCommand("newPackage");
            mi.setIcon(packageImg);
            mi.setEnabled(true);
            smNew.add(mi);
  
            mi = new JMenuItem("Organization Chart Diagram");
            mi.addActionListener(actionListener);
            mi.setActionCommand(C_NEW_ORGANIZATION_CHART_DIAGRAM);
           // mi.setIcon(userCaseDiagramIcon);
            //mi.setEnabled(false);
            smNew.add(mi); 
            
            popupOrgChartDiagramPanelSeparator.add(smNew);
 
            popupOrgChartDiagramPanelSeparator.setOpaque(true);
            popupOrgChartDiagramPanelSeparator.setLightWeightPopupEnabled(true);

        }
        
        return popupOrgChartDiagramPanelSeparator;      
        
    } 

    
    public JPopupMenu getOrganizationChartDiagramPanel(ActionListener actionListener,EditEventManagerI eventManager){ 
        popupOrganizationChartDiagramPanel = new JPopupMenu();
        return getBasicActionToMenuDiagramElement( C_UPDATE_ORGANIZATION_CHART_DIAGRAM, C_OPEN_ORGANIZATION_CHART_DIAGRAM,eventManager);
    } 
    
  

    @Override
    protected void _addCustomMenuItems(JPopupMenu popupMenuPackage, ActionListener actionListener, EditEventManagerI eventManager) {
        JMenuItem    mi = new JMenuItem("Organization Chart Diagram");
        mi.addActionListener(actionListener);
        mi.setActionCommand(C_NEW_ORGANIZATION_CHART_DIAGRAM);
        //mi.setIcon(classDiagramIcon);
        
        JPopupMenu.Separator JSeparator = new JPopupMenu.Separator();
        popupMenuPackage.add(JSeparator);
        popupMenuPackage.add(mi);
        
    }



 
 



   

}
