/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.organizationchart.graphics.ui.diagram.actions;

import com.gacelaenvironment.graphics.ui.action.BasicTreeActionListener;
import java.awt.event.ActionEvent; 

/**
 * 
 * @author Eduardo IT
 */
public class OrganizationTreeActionListener extends BasicTreeActionListener  {

    
    public OrganizationTreeActionListener(){
        super(OrganizationDiagramHelper.instance());
    }

    @Override
    public void _actionPerformed(ActionEvent ae) 
    {
      
        if (ae.getActionCommand().equals(OrganizationTreeMenuOptions.C_UPDATE_ORGANIZATION_CHART_DIAGRAM)) {

                updateOrgChartDiagram();

        }else if (ae.getActionCommand().equals(OrganizationTreeMenuOptions.C_NEW_ORGANIZATION_CHART_DIAGRAM)){ 
                
                createOrgChartDiagram();
                 
        }else if (ae.getActionCommand().equals(OrganizationTreeMenuOptions.C_OPEN_ORGANIZATION_CHART_DIAGRAM)) {

            openOrganizationChart();

        }  
    }
    
     

    private void updateOrgChartDiagram() {
        OrganizationDiagramHelper.instance().updateOrgChartDiagram();
    }

    private void createOrgChartDiagram() {
       OrganizationDiagramHelper.instance().createOrgChartDiagram();
    }

    private void openOrganizationChart() {
         OrganizationDiagramHelper.instance().openElement();
    }





}
