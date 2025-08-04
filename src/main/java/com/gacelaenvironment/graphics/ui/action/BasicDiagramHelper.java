/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.graphics.ui.action;

import com.gacelaenvironment.graphics.dialogs.PackageDialog;
import com.gacelaenvironment.model.ModelPackage;
import com.gacelaenvironment.model.vo.ModelPackageVO;
import com.gacelaenvironment.undoredo.CustomUndoRedoManager;
import com.gacelaenvironment.undoredo.bean.UndoRedoCreateModelObject;
import com.gacelaenvironment.utils.desktop.EditEventManagerI; 
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.awt.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javax.swing.JPopupMenu;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

/**
 *
 * @author Eduardo IT
 */
public abstract class BasicDiagramHelper 
{
    
    protected final Cursor C_WAIT_CURSOR = new Cursor(Cursor.WAIT_CURSOR);
       
    public static String TREE_ICONS_PATH = "/com/gacelaenvironment/desktop/resources/treeicons"; 
    
    private static final ResourceBundle messageGlobalBundle = ResourceBundle.getBundle("com/gacelaenvironment/core/properties/MenuCreator");
     
    
    protected int newEntityCount  = 0;
    
    protected int newDiagramCount = 0;
          
    protected List<String> classNameList;
    
    protected DiagramHelperExternalAction diagramExternalAction;
    
    protected BasicTreeMenuOptions treeMenuOptions;
     
    protected JTree basicDiagramTree;
    
    
    protected JPopupMenu popupMenuPackage   = null;
    
    protected CustomUndoRedoManager customUndoRedoManager;

    public BasicDiagramHelper()
    { 
        classNameList = new ArrayList<>();  
    }
     
    
    /**
     * 
     * @param className
     * @return 
     */
    public boolean isThisElementManaged(String className)
    { 
       if(ModelPackage.class.getSimpleName().equals(className))
       {
           //hay que buscar al padre que sea modelo y no paquete del nodo para asegurarse que se manejara
           //por el helper actual
            TreePath path = basicDiagramTree.getSelectionPath();
            GacelaMutableTreeNode dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();
            GacelaMutableTreeNode dmtnParent = getModelParent((GacelaMutableTreeNode) dmtn.getParent(),ModelPackage.class.getSimpleName());
            
            className = dmtnParent.getModelClassName();
       }
       
       return classNameList.contains(className);
    }
    
    
    public void addClassName(String modelActivity) {
        classNameList.add(modelActivity);
    }    
    
    
    protected String getModelParentId(GacelaMutableTreeNode treeNode ) {
        
        String parentId = null;
        GacelaMutableTreeNode treeNodeParent = getModelParent(treeNode);
        if(treeNodeParent != null)
            parentId = treeNodeParent.getModelId(); 
        
        return parentId;
    } 

    protected GacelaMutableTreeNode getModelParent(GacelaMutableTreeNode treeNode ) {
        
        GacelaMutableTreeNode parentNode = null;
       // GacelaMutableTreeNode treeNodeParent =(GacelaMutableTreeNode) treeNode.getParent();
        if(treeNode!=null){
            if(treeNode.isModel()){
                parentNode = treeNode;
            }else{
                if(treeNode.getParent()!=null){
                    parentNode = getModelParent((GacelaMutableTreeNode)treeNode.getParent());  
                }
            }
        } 
        return parentNode;
    }  
    
    /**
     * busca un nodo que sea de model y que no sea del tipo de clase pasada como
     * parametro
     * @param treeNode
     * @param classNameNoIncluded
     * @return 
     */
    protected GacelaMutableTreeNode getModelParent(GacelaMutableTreeNode treeNode, String classNameNoIncluded) {
   
        GacelaMutableTreeNode parentNode = null;
       // GacelaMutableTreeNode treeNodeParent =(GacelaMutableTreeNode) treeNode.getParent();
        if(treeNode!=null){
            if(treeNode.isModel() && !treeNode.getModelClassName().equals(classNameNoIncluded)){
                parentNode = treeNode;
            }else{
                if(treeNode.getParent()!=null){
                    parentNode = getModelParent((GacelaMutableTreeNode)treeNode.getParent());  
                }
            }
        } 
        return parentNode;        
        
    }    
    
    
    public void insertUndoRedoCreateElement(Object diagramObject, String parentId, String id) {
        boolean isDiagramOpened = diagramExternalAction.isDiagramOpened(id);
        if(customUndoRedoManager!=null)
        customUndoRedoManager.insert(new UndoRedoCreateModelObject(isDiagramOpened,parentId, id ));
    }
    
    public void insertUndoRedoCreateElement(  String parentId, String id) {
        boolean isDiagramOpened = diagramExternalAction.isDiagramOpened(id);
        if(customUndoRedoManager!=null)
        customUndoRedoManager.insert(new UndoRedoCreateModelObject(isDiagramOpened,parentId, id ));
    }       
    
    
    /**
     * 
     * @param gacelaMutableTreeNode 
     */
    public void openElement(GacelaMutableTreeNode gacelaMutableTreeNode)
    { 
        
        String className = gacelaMutableTreeNode.getModelClassName();
        
        if(ModelPackage.class.getSimpleName().equals(className))
        { 
        
            updatePackage();
        
        }else
        {   
            
            String elementId = gacelaMutableTreeNode.getModelId();
           _openElement(gacelaMutableTreeNode,className, elementId); 
           
        }
        
    } 
      
    public void openElement() 
    {
         TreePath path = basicDiagramTree.getSelectionPath();
         GacelaMutableTreeNode dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();
         
         String className = dmtn.getModelClassName();
         String elementId = dmtn.getModelId();    
         _openElement(dmtn, className, elementId);
         
     }    
    
    /**
     * 
     * @param className
     * @param elementId 
     */
    public void openElement(String className, String elementId) 
    {  
        _openElement(null, className, elementId); 
    }

     
     
    /**
     * 
     * @param gacelaMutableTreeNode
     * @param eventManager
     * @return 
     */
    public JPopupMenu getPopupMenu(GacelaMutableTreeNode gacelaMutableTreeNode, EditEventManagerI eventManager) {
       return treeMenuOptions.getPopuMenu(gacelaMutableTreeNode, eventManager);
    }
    
    
    public void createPackage(){
 
        TreePath path = basicDiagramTree.getSelectionPath();
        GacelaMutableTreeNode dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();

        ModelPackageVO modelPackage = new ModelPackageVO();
        modelPackage.setName("package" + newEntityCount++);

        PackageDialog packageDialog = new PackageDialog(diagramExternalAction.getJFrame(), true, diagramExternalAction.getModelInfoHandler());
        packageDialog.setLocationRelativeTo(diagramExternalAction.getJFrame());

        String packageId = getModelParentId(dmtn);  
        List<ModelPackageVO> checkList = null;

        packageDialog.setValues(modelPackage, true, checkList);
        packageDialog.setVisible(true);

        if (packageDialog.processOk) {

            modelPackage.setParentId(packageId);
            diagramExternalAction.getModelInfoHandler().insert(packageId,modelPackage);
            insertUndoRedoCreateElement(packageId, modelPackage.getId()); 
            
        }

        packageDialog.dispose();

    }    
    
    public void updatePackage() {

        
        PackageDialog packageDialog = new PackageDialog(diagramExternalAction.getJFrame(), true, diagramExternalAction.getModelInfoHandler());
        packageDialog.setLocationRelativeTo(diagramExternalAction.getJFrame());

        GacelaMutableTreeNode dmtn;
        TreePath path = basicDiagramTree.getSelectionPath();
        dmtn = (GacelaMutableTreeNode) path.getLastPathComponent();
        ModelPackageVO modelPackageVO = (ModelPackageVO) diagramExternalAction.getModelInfoHandler().getObjectVO(dmtn.getModelId());

        //se busca el listado de hermanos desde el paquete padre
        List<ModelPackageVO> checkList = null;

        packageDialog.setValues(modelPackageVO, false, checkList);
        packageDialog.setVisible(true);

        if (packageDialog.processOk) {
            diagramExternalAction.getModelInfoHandler().update(modelPackageVO);
        }

        packageDialog.dispose();

    } 
    

    public void processRemove() {
        diagramExternalAction.processRemove();
    }  
    
    
    /**
     * 
     * @param strIndex
     * @param fileNameRecent 
     */
    public void openProject(String strIndex, String fileNameRecent) {
        diagramExternalAction.openProject(strIndex,fileNameRecent);
    }
    
  
    /**
     * 
     * @param diagramExternalAction 
     */
    public abstract void init(DiagramHelperExternalAction  diagramExternalAction);

    

    /**
     * 
     * @param gacelaMutableTreeNode 
     * @param className 
     * @param elementId 
     */
    protected abstract void _openElement(GacelaMutableTreeNode gacelaMutableTreeNode,String className, String elementId);  




        
    
}
 

