/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


/*
 * DiagramDialog.java
 *
 * Created on 17-ago-2012, 21:00:35
 */

package com.gacelaenvironment.graphics.dialogs;
 
import com.gacelaenvironment.graphics.ui.diagram.AdditionalPanels;
import com.gacelaenvironment.graphics.ui.diagram.TaggedValuePanel;
import com.gacelaenvironment.graphics.ui.diagram.StereotypePanel;  
import com.gacelaenvironment.graphics.ui.diagram.RelationPanel;
import com.gacelaenvironment.model.ModelPackage;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.model.vo.ModelPackageVO;  
import com.gacelaenvironment.utils.Util;
import com.gacelaenvironment.utils.global.GlobalDialogBehave;
import com.gacelaenvironment.utils.help.GacelaEnvHelpManager;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.ResourceBundle;
import javax.help.HelpSet;
import org.apache.commons.lang3.StringUtils;
/**
 *
 * @author Eduardo IT
 */
public class PackageDialog extends javax.swing.JDialog {
    private static final ResourceBundle classBundle = ResourceBundle.getBundle("com/gacelaenvironment/graphics/dialogs/resource/PackageDialog");


    public ModelPackageVO modelPackageVO; 
    
    
    
    public boolean processOk;
    
    private final TaggedValuePanel taggedValuePanel;
    private final StereotypePanel stereotypePanel;
    private boolean create;
    List<ModelPackageVO> checkList = null;
    private   ModelInfoHandlerI modelInfoHelper;
    private final   RelationPanel relationPanel;
    
    /** Creates new form DiagramDialog
     * @param parent
     * @param modal
     * @param pmodelInfoHelper */
    public PackageDialog(java.awt.Frame parent, boolean modal,ModelInfoHandlerI pmodelInfoHelper) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);
        Util.setDialogImage(this);
        GlobalDialogBehave.setEscapeAndDefaultButtonAction(this,btnSave);
        
       //invocando ayuda
        HelpSet hs = GacelaEnvHelpManager.getInstance().getHelpset();
        GacelaEnvHelpManager.getInstance().getHelpBroker().enableHelpKey(this.getContentPane(), "GE_Model_Pack", hs, "javax.help.SecondaryWindow", "mainSW");
 
        
        processOk = false;
        create = true;
        checkList = null;
        
        this.modelInfoHelper = pmodelInfoHelper;
        
        relationPanel = new RelationPanel(modelInfoHelper); 
        tablePanelPackage.addTab(classBundle.getString("lblRelation"),relationPanel);
        
        taggedValuePanel = new TaggedValuePanel(ModelPackage.class.getSimpleName(),modelInfoHelper); 
        tablePanelPackage.addTab(classBundle.getString("lblTabValues"),taggedValuePanel); 
       
        stereotypePanel = new StereotypePanel(ModelPackage.class.getSimpleName(),modelInfoHelper,taggedValuePanel);
              
        
//        stereotypePanel = new StereotypePanel(ModelPackage.class.getSimpleName(),new StereotypeExternalAction(){
//
//            @Override
//            public void execute(int operation, String stereotypeId) {
//                
//                if(operation==1){
//                    
//                    java.util.List <ArchTaggedValueVO> listTV = modelInfoHelper.getTaggedValueFromStereoType(stereotypeId);
//                    for (ArchTaggedValueVO taggedValues : listTV) {
//                        taggedValuePanel.addTaggedValue(new Element(stereotypeId,taggedValues.getName(), taggedValues.getName(),new ArrayList<String>())); 
//                    }
//                    
//                }else  if(operation==2){
//                    taggedValuePanel.removeAllTaggedValueFromStereotype(stereotypeId); 
//                }
//                
//            }
//        },modelInfoHelper); 
        
        
        
        
        tablePanelPackage.addTab(classBundle.getString("lblTabStereotype"),stereotypePanel);        
    }

    public void setValues(ModelPackageVO pmodelPackage, boolean create, List<ModelPackageVO> checkList){

        processOk = false;
        this.create = create;
        this.checkList = checkList;
        this.modelPackageVO = pmodelPackage;
        this.txtPackageName.setText(this.modelPackageVO.getName()); 
        this.txtComment.setText(this.modelPackageVO.getComment());
         
        this.taggedValuePanel.setValues(this.modelPackageVO.getTaggedValueData(),this.modelPackageVO.getStereotypeIds());
        this.stereotypePanel.setValues(this.modelPackageVO.getStereotypeIds());          
          
        //asociaciones
//        for (ModelAssociation association : modelInfoHelper.getAssociations(this.modelPackageVO.getId())) {
//            relationsList.add(association);
//        }

        //dependencias
//        for (ModelDependency dependency : modelInfoHelper.getModelDependency(this.modelPackageVO.getId())) {
//            relationsList.add(dependency);
//        }
//
//        //generalizacion
//        for (ModelGeneralization generalization : modelInfoHelper.getGeneralizations(this.modelPackageVO.getId())) {
//            relationsList.add(generalization);
//        }
         
        LogicRemoveList relationsList = modelInfoHelper.getAllRelation(this.modelPackageVO.getId());
        relationPanel.setValues(relationsList);
        
        AdditionalPanels.getInstance().add(tablePanelPackage,ModelPackage.class.getSimpleName(), this.modelPackageVO, modelInfoHelper);
        
        
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        tablePanelPackage = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        txtPackageName = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        helpInfoText = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        java.util.ResourceBundle bundle = java.util.ResourceBundle.getBundle("com/gacelaenvironment/graphics/dialogs/resource/PackageDialog"); // NOI18N
        setTitle(bundle.getString("dlpPackageTitle")); // NOI18N
        setName("Form"); // NOI18N

        btnCancel.setText(bundle.getString("btnCancel.text")); // NOI18N
        btnCancel.setMaximumSize(new java.awt.Dimension(80, 25));
        btnCancel.setMinimumSize(new java.awt.Dimension(80, 25));
        btnCancel.setName("btnCancel"); // NOI18N
        btnCancel.setPreferredSize(new java.awt.Dimension(80, 25));
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        btnSave.setText(bundle.getString("btnSave.text")); // NOI18N
        btnSave.setMaximumSize(new java.awt.Dimension(80, 25));
        btnSave.setMinimumSize(new java.awt.Dimension(80, 25));
        btnSave.setName("btnSave"); // NOI18N
        btnSave.setPreferredSize(new java.awt.Dimension(80, 25));
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        tablePanelPackage.setName("tablePanelPackage"); // NOI18N

        jPanel2.setName("jPanel2"); // NOI18N

        txtPackageName.setName("txtPackageName"); // NOI18N

        jLabel1.setText(bundle.getString("lblName")); // NOI18N
        jLabel1.setName("jLabel1"); // NOI18N

        jLabel2.setText(bundle.getString("lblDescription")); // NOI18N
        jLabel2.setName("jLabel2"); // NOI18N

        jScrollPane3.setName("jScrollPane3"); // NOI18N

        txtComment.setColumns(20);
        txtComment.setRows(5);
        txtComment.setName("txtComment"); // NOI18N
        jScrollPane3.setViewportView(txtComment);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPackageName, javax.swing.GroupLayout.DEFAULT_SIZE, 265, Short.MAX_VALUE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtPackageName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
                .addContainerGap())
        );

        tablePanelPackage.addTab(bundle.getString("lblTabGeneral"), jPanel2); // NOI18N

        java.util.ResourceBundle bundle1 = java.util.ResourceBundle.getBundle("com/gacelaenvironment/graphics/properties/message"); // NOI18N
        helpInfoText.setText(bundle1.getString("textHelpInfo")); // NOI18N
        helpInfoText.setName("helpInfoText"); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tablePanelPackage)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(helpInfoText)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tablePanelPackage)
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(helpInfoText))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        processOk = false; 
       setVisible(false);

    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed

        processOk = true;
        if(StringUtils.isEmpty(txtPackageName.getText())){
            //error message
            processOk = false;
            JOptionPane.showMessageDialog(this,
                classBundle.getString("msgErrorPackageEmpty"),classBundle.getString("dlgErrorTitle"),
                    JOptionPane.ERROR_MESSAGE); 
        }

        if(processOk){
 
//            String oldName = create?null:modelPackageVO.getName();
//            if(modelInfoHelper.getPackageNameChecker().checkDuplicateMsg(this,checkList, 
//                        modelPackageVO,txtPackageName.getText(), oldName)){
//            
        if(StringUtils.isEmpty(modelPackageVO.getId())){
            modelPackageVO.setId(Util.generateId());
        }       
        modelPackageVO.setName(txtPackageName.getText());
        
                modelPackageVO.setComment(txtComment.getText());

                modelPackageVO.getTaggedValueData().clear();
                modelPackageVO.getTaggedValueData().addAll(taggedValuePanel.getListEntityTaggedValueData());

                modelPackageVO.getStereotypeIds().clear();
                modelPackageVO.getStereotypeIds().addAll(stereotypePanel.getListEntityStereotypes()); 

                this.setVisible(false);
           // }
        } 
    }//GEN-LAST:event_btnSaveActionPerformed
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel helpInfoText;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane tablePanelPackage;
    private javax.swing.JTextArea txtComment;
    private javax.swing.JTextField txtPackageName;
    // End of variables declaration//GEN-END:variables

}
