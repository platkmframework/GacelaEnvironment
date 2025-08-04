/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.tree;

import com.gacelaenvironment.model.handler.bean.CopyPasteResultBean;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import java.util.List; 

/**
 *
 * @author Eduardo IT
 */
public interface TreeInfoHelper {
     /**
     * Solamente lo elimina del padre en el modelo
     * NO elimina sus relaciones o referencias hacia el
     * @param modelParentId
     * @param modelId 
     */
    public void removeFromParent(String modelParentId, String modelId);

    /**
     * Se inserta en un nuevo padre, no se cambia en las mapas
     * @param modelParentId
     * @param modelId 
     */
    public void insertInParent(String modelParentId, String modelId);    

    /**
     * para el proceso de copiar y pegar en el arbol
     * @param listModelObjectId
     * @param parent
     * @return 
     */
    public CopyPasteResultBean copyPasteProcess(List<String> listModelObjectId,GacelaMutableTreeNode parent);
    
           
    /**
     * 
     * @param listado
     * @return 
     */
    public List<ObjectConfigInfo> removeModelObject(List<GacelaMutableTreeNode> listado );
    
    /**
     * 
     * @param modelOldParentId
     * @param modelNewParentId
     * @param modelId 
     */
    public void dragDropProcess(String modelOldParentId, String modelNewParentId, String modelId);
    
    
//    public void includeTreeNode(GacelaMutableTreeNode parent, ModelPackage modelPackageCloned);
//
//    public void includeTreeNode(GacelaMutableTreeNode parent, ModelClass modelClassCloned, String parentId);
//  
//    public void includeTreeNode(GacelaMutableTreeNode parent, GacelaMutableTreeNode separadorOperTreeNode,
//            Operation operationCloned, String parentId);
//    
    
//    public void includeTreeNode(GacelaMutableTreeNode parent, GacelaMutableTreeNode separadorAttTreeNode,
//            Attributes attributesCloned, String parentId);
//    
//    public void includeTreeNode(GacelaMutableTreeNode parent, ClassDiagramPanel ClassDiagramPanelCloned, String parentId);    


//    public List<ModelClassRemoveResult> getModelClassRemoveResult(ModelPackage modelPackage);
//    
//    public ModelClassRemoveResult getModelClassRemoveResult(ModelClass modelClass);
//    
//    public MoveGroup moveToPackage(ModelPackage parentModelPackage, GacelaMutableTreeNode[] nodes);
//    
//    public MoveGroup moveAttOppToClass(ModelClass parentModelClass, GacelaMutableTreeNode[] nodes);
//    
//    public MoveGroup moveToClass(ModelPackage parentModelPackage, GacelaMutableTreeNode[] nodes);
//    
//    public MoveGroup moveToClassDiagramPanel(ModelPackage parentModelPackage, GacelaMutableTreeNode[] nodes);


}
