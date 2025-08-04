package com.gacelaenvironment.organizationchart.graphics.ui.diagram;

/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



/*
 * ClassDiagramDrawingPanel.java
 *
 * Created on 13-feb-2013, 15:25:14
 */

   
import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.ui.diagram.DrawingViewerPanel; 
import com.gacelaenvironment.graphics.ui.diagram.DefaultContextMenuI;
import com.gacelaenvironment.graphics.ui.diagram.DiagramDrawingBasicPanel;
import com.gacelaenvironment.graphics.ui.diagram.DiagramExternalAction;
import com.gacelaenvironment.utils.CustomAction;
import com.gacelaenvironment.utils.ExternalAction; 
import com.gacelaenvironment.graphics.ui.diagram.DiagramDrawingPanelI;
import com.gacelaenvironment.undoredo.UndoRedoManager;  
import com.gacelaenvironment.model.OrganizationChartDiagramPanel;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;

import com.gacelaenvironment.undoredo.diagram.DiagramEditEventPanelI;  
import com.gacelaenvironment.utils.CustomExternalAction;
import com.gacelaenvironment.utils.CustomExternalParamAction;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;   
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.print.Printable;
import java.util.List;
import java.util.ResourceBundle;
import javax.swing.JPanel;
import javax.swing.TransferHandler;
import org.apache.commons.lang3.StringUtils;



/**
 *
 * @author Eduardo IT
 */
public class OrganizationChartDiagramDrawingPanel extends javax.swing.JPanel implements DiagramDrawingPanelI<OrganizationChartDiagramPanel>,
                     KeyListener, MouseMotionListener,MouseListener,FocusListener,DiagramEditEventPanelI{
   
    
    private OrganizationChartDiagramDrawingHandlerPanel organizationChartDiagramDrawingHandlerPanel;
   
    private OrganizationChartDiagramPanel organizationChartDiagramPanel;
    
    private ModelInfoHandlerI modelInfoHelper;
      
    private String caminoPaquete;
    private final ResourceBundle messageGlobalBundle  = ResourceBundle.getBundle("com/gacelaenvironment/organizationchart/graphics/ui/diagram/resources/OrganizationChartDiagramDrawingPanel");

    
    private DiagramDrawingBasicPanel diagramDrawingBasicPanel;
    
    
    /**
     * 
     * @param organizationChartDiagramPanel
     * @param modelInfoHelper
     * @param undoRedoManager
     * @param defaultContextMenuI
     * @param alwaysRemoveFromModel 
     */
    public OrganizationChartDiagramDrawingPanel(OrganizationChartDiagramPanel organizationChartDiagramPanel,
                        ModelInfoHandlerI modelInfoHelper,
                        UndoRedoManager undoRedoManager, DefaultContextMenuI defaultContextMenuI,
                        boolean alwaysRemoveFromModel) {
        this(organizationChartDiagramPanel, modelInfoHelper, undoRedoManager);
        initComponents();
        
        organizationChartDiagramDrawingHandlerPanel.setContextMenu(defaultContextMenuI);
        organizationChartDiagramDrawingHandlerPanel.setAlwaysRemoveFromModel(alwaysRemoveFromModel);
        
        initButtonActions();
    }
    
    /**
     * 
     * @param organizationChartDiagramPanel
     * @param modelInfoHelper
     * @param undoRedoManager 
     */
    public OrganizationChartDiagramDrawingPanel(OrganizationChartDiagramPanel organizationChartDiagramPanel,
                        ModelInfoHandlerI modelInfoHelper,
                        UndoRedoManager undoRedoManager) {
        initComponents();
        initButtonActions();

        
        
       // setTransferHandler(new TabTransferHandler());
        // messageGlobalBundle = GlobalMessageBundle.instance().getMessageGlobalBundle("gacelaDiagram");
       
        this.organizationChartDiagramPanel = organizationChartDiagramPanel;
        this.modelInfoHelper = modelInfoHelper;
        
       
        this.caminoPaquete = "";  
        lblDiagramPath.setText(getDiagramName() + " " + this.caminoPaquete);
        
        addMouseListener(this);
        addMouseMotionListener(this);
        addKeyListener(this); 
        
        organizationChartDiagramDrawingHandlerPanel = new OrganizationChartDiagramDrawingHandlerPanel(new ExternalAction() { 
            @Override
            public void execute() {
                    initToolBarDiagram("P");
            }
        },this,this.organizationChartDiagramPanel,modelInfoHelper);   
         
        organizationChartDiagramDrawingHandlerPanel.setUndoRedoManager(undoRedoManager);
        //visualComponentDiagramDrawingHandlerPanel.setTransferHandler(new TabTransferHandler());
        scrollPanelDiagram.setIgnoreRepaint(true);
        scrollPanelDiagram.setViewportView(organizationChartDiagramDrawingHandlerPanel); 
        ponerCaminoDiagrama();
        
          
        diagramDrawingBasicPanel  = new DiagramDrawingBasicPanel(organizationChartDiagramDrawingHandlerPanel,messageGlobalBundle);
          
               
    }

      
    @Override
    public void ponerCaminoDiagrama(){

         
        if(organizationChartDiagramPanel!= null && !StringUtils.isEmpty(organizationChartDiagramPanel.getId())){
            this.caminoPaquete = modelInfoHelper.getFullPackageName(organizationChartDiagramPanel.getId());
        }

        lblDiagramPath.setText(getDiagramName()+ " " + this.caminoPaquete);
    }

    public void refrescarCaminoDiagrama(){
        ponerCaminoDiagrama();
    }

    
    public OrganizationChartDiagramPanel getClassDiagramPanel() {
        return organizationChartDiagramPanel;
    }
    
  /**
     * actualiza datos no de una entidad. No actualiza
     * la informacion de relacion 
     */
//    public List<AttribOperDiagramElement> updateDiagramClassData(String modelClassId) {
//       return null;// return visualComponentDiagramDrawingHandlerPanel.updateDiagramClassData(modelClassId);
//    }
    
    @Override
    public void cleanAll() {
        organizationChartDiagramDrawingHandlerPanel.cleanAll();
    }    
    
    

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel2 = new javax.swing.JPanel();
        lblDiagramPath = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        btnPointer = new javax.swing.JToggleButton();
        btnDepartment = new javax.swing.JToggleButton();
        btnEnterprise = new javax.swing.JToggleButton();
        btnNote = new javax.swing.JToggleButton();
        btnNoteLink = new javax.swing.JToggleButton();
        btnActor = new javax.swing.JToggleButton();
        btnDependency = new javax.swing.JToggleButton();
        btnSyncrhonizationBar = new javax.swing.JToggleButton();
        btnApplication = new javax.swing.JToggleButton();
        scrollPanelDiagram = new javax.swing.JScrollPane();

        jSplitPane1.setDividerLocation(25);
        jSplitPane1.setDividerSize(1);
        jSplitPane1.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
        jSplitPane1.setName("jSplitPane1"); // NOI18N

        jPanel2.setName("jPanel2"); // NOI18N

        lblDiagramPath.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        lblDiagramPath.setText("camino del diagrama");
        lblDiagramPath.setName("lblDiagramPath"); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDiagramPath, javax.swing.GroupLayout.DEFAULT_SIZE, 621, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDiagramPath, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
        );

        jSplitPane1.setLeftComponent(jPanel2);

        jPanel1.setName("jPanel1"); // NOI18N

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setName("jScrollPane1"); // NOI18N

        jPanel3.setName("jPanel3"); // NOI18N

        btnPointer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/puntero.png"))); // NOI18N
        btnPointer.setSelected(true);
        java.util.ResourceBundle bundle = java.util.ResourceBundle.getBundle("com/gacelaenvironment/organizationchart/graphics/ui/diagram/resources/OrganizationChartDiagramDrawingPanel"); // NOI18N
        btnPointer.setToolTipText(bundle.getString("btnPointer.toolTipText")); // NOI18N
        btnPointer.setFocusable(false);
        btnPointer.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPointer.setMaximumSize(new java.awt.Dimension(31, 31));
        btnPointer.setMinimumSize(new java.awt.Dimension(31, 31));
        btnPointer.setName("btnPointer"); // NOI18N
        btnPointer.setOpaque(true);
        btnPointer.setPreferredSize(new java.awt.Dimension(31, 31));
        btnPointer.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPointer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPointerActionPerformed(evt);
            }
        });

        btnDepartment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/department.png"))); // NOI18N
        btnDepartment.setToolTipText(bundle.getString("btnDepartment.toolTipText")); // NOI18N
        btnDepartment.setActionCommand("departmentCommand");
        btnDepartment.setFocusable(false);
        btnDepartment.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDepartment.setName("btnDepartment"); // NOI18N
        btnDepartment.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepartmentActionPerformed(evt);
            }
        });

        btnEnterprise.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/enterprise.png"))); // NOI18N
        btnEnterprise.setToolTipText(bundle.getString("btnAssociation.toolTipText")); // NOI18N
        btnEnterprise.setActionCommand("enterpriseCommand");
        btnEnterprise.setFocusable(false);
        btnEnterprise.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEnterprise.setName("btnEnterprise"); // NOI18N
        btnEnterprise.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEnterprise.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnterpriseActionPerformed(evt);
            }
        });

        btnNote.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/note.png"))); // NOI18N
        btnNote.setToolTipText(bundle.getString("btnNote.toolTipText")); // NOI18N
        btnNote.setFocusable(false);
        btnNote.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNote.setName("btnNote"); // NOI18N
        btnNote.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNote.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoteActionPerformed(evt);
            }
        });

        btnNoteLink.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/linkNote.png"))); // NOI18N
        btnNoteLink.setToolTipText(bundle.getString("btnNoteLink.toolTipText")); // NOI18N
        btnNoteLink.setFocusable(false);
        btnNoteLink.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNoteLink.setName("btnNoteLink"); // NOI18N
        btnNoteLink.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNoteLink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoteLinkActionPerformed(evt);
            }
        });

        btnActor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/use_case_diagrama_actor.png"))); // NOI18N
        btnActor.setToolTipText(bundle.getString("btnComposicion.toolTipText_1")); // NOI18N
        btnActor.setFocusable(false);
        btnActor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActor.setName("btnActor"); // NOI18N
        btnActor.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnActor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActorActionPerformed(evt);
            }
        });

        btnDependency.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/dependency.png"))); // NOI18N
        btnDependency.setToolTipText(bundle.getString("btnComposicion.toolTipText_2")); // NOI18N
        btnDependency.setFocusable(false);
        btnDependency.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDependency.setName("btnDependency"); // NOI18N
        btnDependency.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnDependency.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDependencyActionPerformed(evt);
            }
        });

        btnSyncrhonizationBar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/fork_join.png"))); // NOI18N
        btnSyncrhonizationBar.setToolTipText(bundle.getString("btnComposicion.toolTipText_3")); // NOI18N
        btnSyncrhonizationBar.setFocusable(false);
        btnSyncrhonizationBar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSyncrhonizationBar.setName("btnSyncrhonizationBar"); // NOI18N
        btnSyncrhonizationBar.setPreferredSize(new java.awt.Dimension(49, 25));
        btnSyncrhonizationBar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSyncrhonizationBar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSyncrhonizationBarActionPerformed(evt);
            }
        });

        btnApplication.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gacelaenvironment/organizationchart/graphics/ui/icons/department.png"))); // NOI18N
        btnApplication.setToolTipText(bundle.getString("btnApplication.toolTipText")); // NOI18N
        btnApplication.setActionCommand("departmentCommand");
        btnApplication.setFocusable(false);
        btnApplication.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnApplication.setName("btnApplication"); // NOI18N
        btnApplication.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnApplication.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplicationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnSyncrhonizationBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnDependency, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnApplication, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnPointer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 26, Short.MAX_VALUE)
                                    .addComponent(btnActor, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnEnterprise, javax.swing.GroupLayout.PREFERRED_SIZE, 26, Short.MAX_VALUE)))
                    .addComponent(btnNote, 0, 0, Short.MAX_VALUE)
                    .addComponent(btnNoteLink, 0, 0, Short.MAX_VALUE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel3Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnDepartment, btnEnterprise, btnNote, btnNoteLink, btnPointer});

        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPointer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEnterprise, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnApplication, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnActor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDependency, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSyncrhonizationBar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNote, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNoteLink, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(323, Short.MAX_VALUE))
        );

        jPanel3Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnDepartment, btnEnterprise, btnNote, btnNoteLink, btnPointer});

        jScrollPane1.setViewportView(jPanel3);

        scrollPanelDiagram.setName("scrollPanelDiagram"); // NOI18N
        scrollPanelDiagram.setOpaque(false);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPanelDiagram, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 483, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(scrollPanelDiagram)
                .addGap(11, 11, 11))
        );

        jSplitPane1.setRightComponent(jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1)
        );
    }// </editor-fold>//GEN-END:initComponents

private void btnEnterpriseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnterpriseActionPerformed
    initDrawProcess("ENTERPRISE", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_ENTERPRISE);   
     
}//GEN-LAST:event_btnEnterpriseActionPerformed

private void btnPointerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPointerActionPerformed
    initDrawProcess("P", OrganizationChartDiagramDrawingHandlerPanelI.POINTER_OPTION ); 
}//GEN-LAST:event_btnPointerActionPerformed

private void btnNoteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoteActionPerformed
    initDrawProcess("NOTA", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_NOTE ); 
}//GEN-LAST:event_btnNoteActionPerformed

private void btnNoteLinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoteLinkActionPerformed
     initDrawProcess("LINKNOTA", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_RELACION);
     organizationChartDiagramDrawingHandlerPanel.setSubRelationAction(OrganizationChartDiagramDrawingHandlerPanelI.CREATE_NOTE_LINK);
     organizationChartDiagramDrawingHandlerPanel.setLineType(Line.OBLICUE_MULTI_LINE);
}//GEN-LAST:event_btnNoteLinkActionPerformed

    private void btnActorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActorActionPerformed
       initDrawProcess("ACTOR", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_USER); 
    }//GEN-LAST:event_btnActorActionPerformed

    private void btnDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepartmentActionPerformed
        initDrawProcess("DEPARTMENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_DEPARTMENT);  
    }//GEN-LAST:event_btnDepartmentActionPerformed

    private void btnDependencyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDependencyActionPerformed
    initDrawProcess("DEPENDENCY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_RELACION); 
    organizationChartDiagramDrawingHandlerPanel.setSubRelationAction(OrganizationChartDiagramDrawingHandlerPanelI.CREATE_ORGANIZATION_CHART_DEPENDENCY);
    organizationChartDiagramDrawingHandlerPanel.setLineType(Line.RECT_MULTI_LINE);
    }//GEN-LAST:event_btnDependencyActionPerformed

    private void btnSyncrhonizationBarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSyncrhonizationBarActionPerformed
        initDrawProcess("SB", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_ORGANIZATION_CHART_SynChronizationBar );
    }//GEN-LAST:event_btnSyncrhonizationBarActionPerformed

    private void btnApplicationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplicationActionPerformed
        initDrawProcess("APPLICATION", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_APPLICATION);  
    }//GEN-LAST:event_btnApplicationActionPerformed

    @Override
    public void mousePressed(MouseEvent e) {
//       if(this.onClickExternalAction!=null){
//           this.onClickExternalAction.execute(this);
//       }
//       visualComponentDiagramDrawingHandlerPanel.mousePressed(e);
    }
    


    @Override
    public void mouseReleased(MouseEvent e) {
   
        
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) { 
        String figura = diagramDrawingBasicPanel.getNombreFigura();
        lblDiagramPath.setText(getDiagramName() + " " + caminoPaquete + figura); 
    }

    
    @Override
    public void mouseEntered(MouseEvent e){
        
    }


    @Override
    public void keyPressed(KeyEvent e) {
         organizationChartDiagramDrawingHandlerPanel.keyPressed(e);
    }

    @Override
    public void mouseClicked(MouseEvent e){}
    @Override
    public void mouseExited(MouseEvent e){}
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}

     
    private void initToolBarDiagram(String btnActivo){
        
        btnPointer.setSelected("P".equals(btnActivo));
        
        btnDepartment.setSelected("DEPARTMENT".equals(btnActivo));
        
        btnEnterprise.setSelected("ENTERPRISE".equals(btnActivo));
        
//        btnRol.setSelected("ROL".equals(btnActivo));
//        
//        btnGroup.setSelected("GROUP".equals(btnActivo));
//        
//        btnProfile.setSelected("PROFILE".equals(btnActivo));
        
        btnActor.setSelected("ACTOR".equals(btnActivo));
        
        btnDependency.setSelected("DEPENDENCY".equals(btnActivo));
        
        btnSyncrhonizationBar.setSelected("SB".equals(btnActivo));
        
        btnNote.setSelected("NOTA".equals(btnActivo));
        
        btnNoteLink.setSelected("LINKNOTA".equals(btnActivo));
         
         
        
    }
    
    
    private void initDrawProcess(String btnActivo, int diagramOption  ){
        
        organizationChartDiagramDrawingHandlerPanel.setCurrentOption(diagramOption ); 
        organizationChartDiagramDrawingHandlerPanel.cleanAll();
        initToolBarDiagram(btnActivo);     
    }
    
  
    

    @Override
    public void loadShapes() {
       organizationChartDiagramDrawingHandlerPanel.loadShapes();
   }

    

    @Override
    public void zoomIn() {
        organizationChartDiagramDrawingHandlerPanel.zoomIn();
    }

    @Override
    public void zoomOut() {
        organizationChartDiagramDrawingHandlerPanel.zoomOut();
    }

    @Override
    public boolean isOpened() {
        return organizationChartDiagramPanel.isOpened();
    }

    @Override
    public List<CustomShape>  updateDiagramByObjectConfigInfo(ObjectConfigInfo objectConfigInfo){
        return organizationChartDiagramDrawingHandlerPanel.updateDiagramByObjectConfigInfo(objectConfigInfo );
    }

    @Override
    public List<CustomShape>  updateDiagramByObjectConfigInfo(List<ObjectConfigInfo> listObjectConfigInfo) {
        return organizationChartDiagramDrawingHandlerPanel.updateDiagramByObjectConfigInfo(listObjectConfigInfo);
    }
    
    
    @Override
    public void refreshShapeByModelId(List<String> listModelIds) {
       organizationChartDiagramDrawingHandlerPanel.refreshShapeByModelId(listModelIds);
    }
    

    @Override
    public List<CustomShape> removeDrawObject(Object diagramObject) {
        return organizationChartDiagramDrawingHandlerPanel.removeDrawObject(diagramObject);
    }

    @Override
    public void createShapeByTranferAction(double x, double y, List<String> modelObject) {
       organizationChartDiagramDrawingHandlerPanel.createShapesByTranferAction(x,y,modelObject); 
    
    }
     
    
    @Override
    public String getDiagramId() {
        return organizationChartDiagramPanel.getId();
    }    
    

    @Override
    public void setLineType(int lineType) {
        organizationChartDiagramDrawingHandlerPanel.setLineType(lineType);
    }

    @Override
    public void setUsingDraggSimulation(boolean selected) {
       organizationChartDiagramDrawingHandlerPanel.setUsingDraggSimulation(selected);
    }

    @Override
    public void setDiagramTransferHandler(TransferHandler transferHandler) {
       organizationChartDiagramDrawingHandlerPanel.setTransferHandler(transferHandler);
    }
     
    
    @Override
    public void setExternalMainWindowAction(CustomExternalAction externalAction) {
          organizationChartDiagramDrawingHandlerPanel.setExternalMainWindowAction(externalAction);
    }    
    
    @Override
    public void setZoomPercentage(int zoomPercentage) {
        organizationChartDiagramDrawingHandlerPanel.setZoomPercentage(zoomPercentage);
         
       // double m_zoom =  zoomPercentage/  100.0;
        
//        if(m_zoom<1){
//        scrollPanelDiagram.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
//        scrollPanelDiagram.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
//        }else{
//         scrollPanelDiagram.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
//        scrollPanelDiagram.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
//        }
    }

    @Override
    public void setDrawingViewerPanel(DrawingViewerPanel drawingViewerPanel) {
        organizationChartDiagramDrawingHandlerPanel.setDrawingViewerPanel(drawingViewerPanel);
    }    
    
    @Override
    public void refrescarVisor() {
        organizationChartDiagramDrawingHandlerPanel.refrescarVisor();
    }    
    
    @Override
    public boolean isAnyElementSelected() {
       
        
        
        
        return organizationChartDiagramDrawingHandlerPanel.getListSelectedShapes().size()>0;
    }
    
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnActor;
    private javax.swing.JToggleButton btnApplication;
    private javax.swing.JToggleButton btnDepartment;
    private javax.swing.JToggleButton btnDependency;
    private javax.swing.JToggleButton btnEnterprise;
    private javax.swing.JToggleButton btnNote;
    private javax.swing.JToggleButton btnNoteLink;
    private javax.swing.JToggleButton btnPointer;
    private javax.swing.JToggleButton btnSyncrhonizationBar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JLabel lblDiagramPath;
    private javax.swing.JScrollPane scrollPanelDiagram;
    // End of variables declaration//GEN-END:variables

    @Override
    public DrawingViewerPanel getDrawingViewerPanel() {
       return organizationChartDiagramDrawingHandlerPanel.getDrawingViewerPanel();
    }

    @Override
    public String getZoomPercentage() {
        return organizationChartDiagramPanel.getZoom();
    }

    public String getDiagramType() {
        return "organizationChartDiagramDrawingPanel";
    }

    @Override
    public List getSelectedModelElements() {
         return organizationChartDiagramDrawingHandlerPanel.getSelectedModelElements();
    }

    @Override
    public void setDiagramExternalAction(DiagramExternalAction diagramExternalAction) {
       organizationChartDiagramDrawingHandlerPanel.setDiagramExternalAction(diagramExternalAction);
    }
    
    @Override
    public void setRefreshDiagramAction(CustomAction customAction) {
       organizationChartDiagramDrawingHandlerPanel.setCustomAction(customAction);
    }    

    @Override
    public JPanel getHandlerPanel() {
        return organizationChartDiagramDrawingHandlerPanel;
    }

    @Override
    public OrganizationChartDiagramPanel getDiagramPanelObject() {
      return organizationChartDiagramPanel;
    }

    @Override
    public void focusGained(FocusEvent e) {
        
    }

    @Override
    public void focusLost(FocusEvent e) {
    }

    @Override
    public void scrollToDiagramElement(String diagramElementId) {
        diagramDrawingBasicPanel.scrollToDiagramElement(diagramElementId, getWidth(), getHeight(), scrollPanelDiagram);
    }
 
    @Override
    public Printable getPrintable() {
        return organizationChartDiagramDrawingHandlerPanel.getPrintable();
    }

    @Override
    public void reload() {
        organizationChartDiagramDrawingHandlerPanel.reDraw();
    }
 

    @Override
    public boolean copy() {
        return organizationChartDiagramDrawingHandlerPanel.copy();
    }

    @Override
    public boolean paste() {
       return organizationChartDiagramDrawingHandlerPanel.paste();
    }

    @Override
    public void delete() {
        organizationChartDiagramDrawingHandlerPanel.delete();
    }

    @Override
    public void newModelObjectPaste() {
        organizationChartDiagramDrawingHandlerPanel.newModelObjectPaste();
    }

    @Override
    public boolean isAnyDiagramElementSelected() {
        return organizationChartDiagramDrawingHandlerPanel.isAnyElementSelected();
    }

    @Override
    public boolean isAnyDiagramElementReadyToPaste() {
        return organizationChartDiagramDrawingHandlerPanel.isAnyDiagramElementReadyToPaste();
    }

    @Override
    public void removeFromModelObject() {
        organizationChartDiagramDrawingHandlerPanel.removeFromModelObject();
    }

    @Override
    public void setExternalActionEditEvent(ExternalAction externalActionEditEvent) {
        organizationChartDiagramDrawingHandlerPanel.setExternalActionEditEvent(externalActionEditEvent);
    }

    private void initButtonActions() {
        
        btnDepartment.addMouseListener(this);
        btnEnterprise.addMouseListener(this);
//        btnGroup.addMouseListener(this);
//        btnProfile.addMouseListener(this);
        
    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        
//        if(MenuCreator.bpmTaskCommand.equals(e.getActionCommand())){
//        
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_TASK);  
//        
//        }else if(MenuCreator.bpmReceiveTaskCommand.equals(e.getActionCommand())){
//            
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_TASK_RECEIVE);  
//            
//        }else if(MenuCreator.bpmSendTaskCommand.equals(e.getActionCommand())){
//            
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_TASK_SEND);  
//            
//        }else if(MenuCreator.bpmServiceTaskCommand.equals(e.getActionCommand())){
//            
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_TASK_SERVICE);  
//            
//        }else if(MenuCreator.bpmHandTaskCommand.equals(e.getActionCommand())){
//            
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPNTASK_TASK_HAND);  
//            
//        }else if(MenuCreator.bpmScriptCommand.equals(e.getActionCommand())){
//            
//            initDrawProcess("TASK", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_TASK_SCRIPT);  
//            
//        }else if(MenuCreator.bpmEventFinalCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT);  
//            
//        }else if(MenuCreator.bpmEventFinalCancelacionCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT_CANCELLATION);  
//            
//        }else if(MenuCreator.bpmEventFinalErrorCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT_ERROR);  
//            
//        }else if(MenuCreator.bpmEventFinalMensajeCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT_MESSAJE);  
//            
//        }else if(MenuCreator.bpmEventFinalSenalCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT_SIGNAL);  
//            
//        }else if(MenuCreator.bpmEventFinalTerminadorCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("END_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_FINAL_EVENT_TERMINATOR);  
//            
//        }else if(MenuCreator.bpmEventItermadiateCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT);  
//            
//        }else if(MenuCreator.bpmEventItermadiateCancelationCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_CANCELATION);  
//            
//        }else if(MenuCreator.bpmEventItermadiateCompensationCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_COMPENSATION);  
//            
//        }else if(MenuCreator.bpmEventItermadiateEnlaceBucleCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_ENLACE_BUCLE);  
//            
//        }else if(MenuCreator.bpmEventItermadiateEnlaceReduceSeqCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_REDUCE_SEQUENCE);  
//            
//        }else if(MenuCreator.bpmEventItermadiateErrorCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_ERROR);  
//            
//        }else if(MenuCreator.bpmEventItermadiateMessajeReceiveCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_RECEIVE_MESSAJE);  
//            
//        }else if(MenuCreator.bpmEventItermadiateMessajeSendCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_SEND_MESSAJE);  
//            
//        }else if(MenuCreator.bpmEventItermadiateSingalReceiveCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_ENTER_SIGNAL);  
//            
//        }else if(MenuCreator.bpmEventItermadiateSingalSendCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_SEND_SIGNAL);  
//            
//        }else if(MenuCreator.bpmEventItermadiatTemporalizatorCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("INTERMEDIATE_EVENT", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_INTERMEDIATE_EVENT_TEMPORALIZATOR);  
//            
//        }else if(MenuCreator.bpmGateWayComplexCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("GATEWAY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_GATEWAY_COMPLEX);  
//            
//        }else if(MenuCreator.bpmGateWayEventCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("GATEWAY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_GATEWAY_EVENT);  
//            
//        }else if(MenuCreator.bpmGateWayInclusiveCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("GATEWAY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_GATEWAY_INCLUSIVE);  
//            
//        }else if(MenuCreator.bpmGateWayComplexCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("GATEWAY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_GATEWAY_COMPLEX);  
//            
//        }else if(MenuCreator.bpmGateExclusiveCommand.equals(e.getActionCommand())){
//            
//               initDrawProcess("GATEWAY", OrganizationChartDiagramDrawingHandlerPanelI.CREATE_BMPN_GATEWAY_EXCLUSIVE);  
//            
//        }
//    }

    @Override
    public void setCustomExternalParamAction(CustomExternalParamAction<String, Object> customExternalParamAction) {
       organizationChartDiagramDrawingHandlerPanel.setCustomExternalParamAction(customExternalParamAction);
    }

    @Override
    public void openPanelProperties(MouseEvent e,CustomShape customShape) {
    }

    @Override
    public void updatePanelProperties(String modelId, String action) {
    }

    @Override
    public String getDiagramName() {
        return  organizationChartDiagramPanel.getName();
    }

    @Override
    public String getDiagramClassName() {
        return OrganizationChartDiagramPanel.class.getSimpleName();
    }
    
}
