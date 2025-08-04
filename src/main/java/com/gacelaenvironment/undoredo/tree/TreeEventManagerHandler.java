/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.tree;

import com.gacelaenvironment.model.handler.bean.CopyPasteResultBean;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.undoredo.UndoRedoManager;
import com.gacelaenvironment.undoredo.bean.tree.UndoRedoTreeCopyPasteBean;
import com.gacelaenvironment.undoredo.bean.tree.UndoRedoTreeMoveBean;
import com.gacelaenvironment.undoredo.bean.tree.UndoRedoTreeMoveGroupBean;
import com.gacelaenvironment.model.tree.xml.TreeEvenManagerMappingHandler;
import com.gacelaenvironment.model.tree.TreeElement;
import com.gacelaenvironment.undoredo.CustomUndoRedoManager;
import com.gacelaenvironment.undoredo.bean.UndoRedoDeleteModelObject;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import javax.swing.JTree; 
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import org.apache.commons.lang3.StringUtils;


/**
 * Gestiona los procesos involucrados en el arbol
 * de datos del modelo
 * 
 * @author Eduardo IT
 */
public class TreeEventManagerHandler {
    
    private TreeInfoHelper treeInfoHelper;
    private UndoRedoManager undoRedoManager;
    private TreeEvenManagerMappingHandler treeEvenManagerMappingHandler;
    
    
    public TreeEventManagerHandler(UndoRedoManager pundoRedoManager, TreeInfoHelper ptreeInfoHelper,
            TreeEvenManagerMappingHandler treeEvenManagerMappingHandler) {
        this.treeInfoHelper = ptreeInfoHelper; 
        this.undoRedoManager = pundoRedoManager;
        this.treeEvenManagerMappingHandler = treeEvenManagerMappingHandler;
    }
    
    
     
    /**
     * Finaliza el proceso de drag drop.
     * - Quitar de su padre en el arbol
     * - Poner en su nuevo padre en el arbol(taget)
     * - Quitar de su padre en el modelo
     * - Poner en su nuevo padre en el modelo
 
     * @param target
     * @param selectedElements 
     */
    public void finish_drag_drop(GacelaMutableTreeNode target,
                                                  List<GacelaMutableTreeNode> selectedElements){
        
        
        if(selectedElements!=null && !selectedElements.isEmpty()){
            
            //undoredo
            UndoRedoTreeMoveGroupBean moveGroup = null;
            UndoRedoTreeMoveBean moveElement = null;
            if(undoRedoManager!=null){
                moveGroup = new UndoRedoTreeMoveGroupBean();
            }            
            
            //si los identificadore llegan a ser null es porque esta en la raiz
            //por lo que no tiene padre, pertenece a GacelaModel
            String modelId = null;
            String modelOldParentId = null;
            String modelNewParentId = target.getModelId();
            for (int i = 0; i < selectedElements.size(); i++){
                
                GacelaMutableTreeNode childGacelaMutableTreeNode = selectedElements.get(i);
                modelId = childGacelaMutableTreeNode.getModelId();
                modelOldParentId = findModelParentIdFromTreeNode(childGacelaMutableTreeNode);
                
                //informacion para el undoredo
                if(undoRedoManager != null){
                  moveElement = new UndoRedoTreeMoveBean(treeEvenManagerMappingHandler.getJTree(childGacelaMutableTreeNode.getTreeBelongId()));
                  moveElement.setModelId(modelId);
                  moveElement.setModelOldParentId(modelOldParentId);
                  moveElement.setModelNewParentId(modelNewParentId);
                  
                  moveElement.setTreeNode(childGacelaMutableTreeNode);
                  moveElement.setOldParentTreeNode((GacelaMutableTreeNode)childGacelaMutableTreeNode.getParent());
                  moveElement.setNewParentTreeNode(target);
                  
                  moveGroup.addMoveElement(moveElement);
                }
                
                treeInfoHelper.dragDropProcess(modelOldParentId,modelNewParentId,modelId);
                
//                //TRABAJO EN EL ARBOL
//                //1-quitandolo del nodo padre
//                ((DefaultTreeModel) tree.getModel()).
//                               removeNodeFromParent((MutableTreeNode)childGacelaMutableTreeNode);
//                
//                //2-poniendolo en el nuevo padre
//                //  si lleva separador, ponerlo en el separdor
//                GacelaMutableTreeNode newParentGacelaMutableTreeNode = findFisicalParentInTree(target,childGacelaMutableTreeNode.getElementClassName());
//                newParentGacelaMutableTreeNode.add(childGacelaMutableTreeNode);
//                childGacelaMutableTreeNode.setIdParentNode(newParentGacelaMutableTreeNode.getId());
                
                //trabajo undo redo
//                if(undoRedoManager != null){
//                    moveElement.setNewParentTreeNode(newParentGacelaMutableTreeNode);
//                    moveGroup.addMoveElement(moveElement); 
//                }
                
//                //TRABAJO CON EL MODELO
//                //1-borrarlo del antiguo padre 
//                treeInfoHelper.removeFromParent(modelOldParentId, modelId); 
//                //2-insertarlo en el nuevo padre
//                treeInfoHelper.insertInParent(modelNewParentId, modelId);
//                 
            }
            
            //((DefaultTreeModel )tree.getModel()).nodeStructureChanged(target);
             
            //undoredo
            if(undoRedoManager!=null){
                undoRedoManager.insert(moveGroup);
            }
        
        }
        
    }
    
    
    /**
     * 
     * @param listado
     * @return 
     */
    public List<String> finishRemove(List<GacelaMutableTreeNode> listado) {
        
        List<ObjectConfigInfo> list = new ArrayList<>();
        List<String> removedOpenedDiagramList = null;
            
        if(listado!=null && listado.size()>0){
            
//            for (int i = 0; i < listado.size(); i++) {
//                GacelaMutableTreeNode gacelaMutableTreeNode = listado.get(i);
//                ObjectConfigInfo objectConfigInfo = treeInfoHelper.removeModelObject(gacelaMutableTreeNode.getModelParentId(), gacelaMutableTreeNode.getModelId());
//                if(objectConfigInfo!=null){
//                    list.add(objectConfigInfo);
//                }
//            }

          list =  treeInfoHelper.removeModelObject(listado);
            
        }
        
        //UNDO REDO
        if(list!=null && list.size()>0){
            
            removedOpenedDiagramList = removedOpenedDiagrams(list);
            
            UndoRedoDeleteModelObject undoRedoDeleteShape = new UndoRedoDeleteModelObject(null, removedOpenedDiagramList, list );
            //CustomUndoRedoManager.instance().insert(undoRedoDeleteShape);         
        
        }
         
        return removedOpenedDiagramList;
        
    }   
    
    

    /**
     * metodo auxiliar para buscar si hay diagramas abiertos eliminados
     */
    private List<String> removedOpenedDiagrams(List<ObjectConfigInfo> listObjectConfigInfo) {
        
        List<String> list = new ArrayList<>();
        if(listObjectConfigInfo!=null){
        
            for (int i = 0; i < listObjectConfigInfo.size(); i++) {
                ObjectConfigInfo objectConfigInfo = listObjectConfigInfo.get(i);
                if(objectConfigInfo.isOpenedDiagram()){ 
                    list.add(objectConfigInfo.getModelId());
                }
                
                list.addAll(removedOpenedDiagrams(objectConfigInfo.getListObjectConfigInfoChild()));
            }
        }
        
        return list;
    }
    
    
    /**
     * -El target no se puede mover para el mismo
     * -Elimina todos los elementos(hijos) cuyos padres tambien
     *  estan seleccionados 
     * -No se pueden mover hijos del target para mismo target, en este caso
     *  son hijos inmediatos.Ejemplo un paquete puede ir para el padre del padre,
     *  por lo que hay que tener en cuenta los separadores, para entonces buscar
     * el padre mas arriba
     * -El target no puede ser hijo de ninguno seleccionado
     * 
     * @param target
     * @param selectedElements 
     * @return  
     */
    public boolean canStar_DragDrop(GacelaMutableTreeNode target,
                                                  List<GacelaMutableTreeNode> selectedElements){
    
        boolean startProcess = true;
       
//        Object modelObject = treeInfoHelper.getModelObjectById(target.getId());
        String simpleClassName = target.getModelClassName(); 
//        if(modelObject != null){
//            simpleClassName = modelObject.getClass().getSimpleName();
//        }else if(modelObject == null && "GacelaModel".equals(target.getElementClassName())){
//            simpleClassName = "GacelaModel";
//             
//        }else{
//            return false;
//        }
        if(StringUtils.isEmpty(simpleClassName)){
            return false;
        }
 
        
        TreeElement treeElement = treeEvenManagerMappingHandler.getTreeElement(simpleClassName);
        if(treeElement == null){
            return false; 
        }
        
        //lista de elementos a eliminar de la lista
        List<GacelaMutableTreeNode> removeList = new ArrayList<>();
        if(selectedElements!=null && !selectedElements.isEmpty()){
        
            //el target no puede moverse para el mismo
            if(selectedElements.contains(target)){
                return false;
            }else{
            
                //Elimina todos los elementos(hijos) cuyos padres tambien
                // estan seleccionados
                for(int i = 0; i < selectedElements.size(); i++) {
                    GacelaMutableTreeNode GacelaMutableTreeNode =  selectedElements.get(i) ;
 
                    if(!removeList.contains(GacelaMutableTreeNode)){ 
                        //es hijo de algun nodo en la lista
                        if(isNodeAscendingChilddFromList(GacelaMutableTreeNode,selectedElements)){ 
                            removeList.add(GacelaMutableTreeNode); 
                        }else{ 
                            
                            //chequear que ninguno sea hijo inmediato del target
                            if(isInmediateChild(target,GacelaMutableTreeNode)){
                                startProcess = false;
                                break;
                            }
                            
                            //el target no puede ser hijo de ninguno de los seleccionados
                            if(isNodeAscendingChild(GacelaMutableTreeNode,target )){ 
                                startProcess = false; 
                                break;
                            } 
                            
                            //el target los debe contener a todos
                            if( !(treeElement.getContainElementList().contains(GacelaMutableTreeNode.getModelClassName()))){
                                startProcess = false; 
                                break;
                            }
                            // modelObject = treeInfoHelper.getModelObjectById(GacelaMutableTreeNode.getId()); 
                            //if( modelObject!=null && !(treeElement.getContainElementList().contains(modelObject.getClass().getSimpleName()))){
                            //    startProcess = false; 
                            //    break;
                            //}
                        }
                    } 
                }
                
                if(startProcess && !removeList.isEmpty()){
                    selectedElements.removeAll(removeList);
                }
                startProcess = startProcess && !selectedElements.isEmpty();
                
            }
        }else{
            startProcess = false;
        } 
        
        return startProcess;
    
    }
    
    
    public boolean canStar_CopyPaste(GacelaMutableTreeNode target,
                                                  List<GacelaMutableTreeNode> selectedElements){
    
        boolean startProcess = true;
       
//        Object modelObject = treeInfoHelper.getModelObjectById(target.getId());
        String simpleClassName = target.getModelClassName(); 
//        if(modelObject != null){
//            simpleClassName = modelObject.getClass().getSimpleName();
//        }else if(modelObject == null && "GacelaModel".equals(target.getElementClassName())){
//            simpleClassName = "GacelaModel";
//             
//        }else{
//            return false;
//        }
        if(StringUtils.isEmpty(simpleClassName)){
            return false;
        }
        

        
        
        TreeElement treeElement = treeEvenManagerMappingHandler.getTreeElement(simpleClassName);
        if(treeElement == null){
            return false; 
        }
        
        //lista de elementos a eliminar de la lista
        List<GacelaMutableTreeNode> removeList = new ArrayList<>();
        if(selectedElements!=null && !selectedElements.isEmpty()){
        
            //el target no puede moverse para el mismo
            if(selectedElements.contains(target)){
                return false;
            }else{
            
                //Elimina todos los elementos(hijos) cuyos padres tambien
                // estan seleccionados
                for(int i = 0; i < selectedElements.size(); i++) {
                    GacelaMutableTreeNode GacelaMutableTreeNode =  selectedElements.get(i) ;
 
                    if(!removeList.contains(GacelaMutableTreeNode)){ 
                        //es hijo de algun nodo en la lista
                        if(isNodeAscendingChilddFromList(GacelaMutableTreeNode,selectedElements)){ 
                            removeList.add(GacelaMutableTreeNode); 
                        }else{ 
                            
                            //chequear que ninguno sea hijo inmediato del target
//                            if(isInmediateChild(target,GacelaMutableTreeNode)){
//                                startProcess = false;
//                                break;
//                            }
                            
                            //el target no puede ser hijo de ninguno de los seleccionados
                            if(isNodeAscendingChild(GacelaMutableTreeNode,target )){ 
                                startProcess = false; 
                                break;
                            } 
                            
                            //el target los debe contener a todos
                            if( !(treeElement.getContainElementList().contains(GacelaMutableTreeNode.getModelClassName()))){
                                startProcess = false; 
                                break;
                            }
                            // modelObject = treeInfoHelper.getModelObjectById(GacelaMutableTreeNode.getId()); 
                            //if( modelObject!=null && !(treeElement.getContainElementList().contains(modelObject.getClass().getSimpleName()))){
                            //    startProcess = false; 
                            //    break;
                            //}
                        }
                    } 
                }
                
                if(startProcess && !removeList.isEmpty()){
                    selectedElements.removeAll(removeList);
                }
                startProcess = startProcess && !selectedElements.isEmpty();
                
            }
        }else{
            startProcess = false;
        } 
        
        return startProcess;
    
    }    

    /**
     * Elimina todos los elementos(hijos) cuyos padres tambien
     * @param selectedElements
     * @return 
     */
    public boolean can_delete(List<GacelaMutableTreeNode> selectedElements) {
        
        boolean startProcess = true;
        List<GacelaMutableTreeNode> removeList = new ArrayList<>();
        
        for(int i = 0; i < selectedElements.size(); i++) {
            GacelaMutableTreeNode GacelaMutableTreeNode =  selectedElements.get(i) ;

            if(!removeList.contains(GacelaMutableTreeNode)){ 
                //es hijo de algun nodo en la lista
                if(isNodeAscendingChilddFromList(GacelaMutableTreeNode,selectedElements)){ 
                    removeList.add(GacelaMutableTreeNode); 
                }
                
                if(!GacelaMutableTreeNode.isModel()){
                    removeList.add(GacelaMutableTreeNode);  
                }
                
            }
            
        }
        
        if(startProcess && !removeList.isEmpty()){
            selectedElements.removeAll(removeList);
        }
        
        startProcess = startProcess && !selectedElements.isEmpty();     
        
        return startProcess;
        
    }
    

    /**
     * Por cada elemento de la lista verifica si es hijo de algun elemento
     * @param target
     * @param selectedElements
     * @return 
     */
    private boolean isNodeAscendingChilddFromList(GacelaMutableTreeNode child, 
                                                List<GacelaMutableTreeNode> selectedElements) {
        
        boolean isChild = false;
        
        for (int i = 0; i < selectedElements.size(); i++) {
            GacelaMutableTreeNode parent = selectedElements.get(i);
            if (!parent.equals(child) && isNodeAscendingChild(parent,child)){ 
                isChild = true;
                break;
            }
        }
        
        return isChild;
        
    }

    /**
     * Verifica de manera recursiva(ascendente) si parent es padre de child
     * o de alguno de sus padres
     * @param parent
     * @param child
     * @return 
     */
    private boolean isNodeAscendingChild(TreeNode parent, TreeNode child) {
        
         boolean isChild = false;
        
        if(child.getParent()!=null){
            if(parent.equals(child.getParent())){
                isChild = true;
            }else if(isNodeAscendingChild(parent, child.getParent())){
                 isChild = true;
            }
        } 
        
        return isChild;
    }

    /**
     * -Busca en el arbol el primer objet cuyo tipo sea de su padre que encuentre
     * que forme parte de sus posibles padres en el modelo
     * -Busca una lista de sus posibles padres
     * -De manera recurisva por sus padres busca quien 
     * lo contenga.
     * @param GacelaMutableTreeNode
     * @return 
     */
    private String findModelParentIdFromTreeNode(GacelaMutableTreeNode GacelaMutableTreeNode) {
        
        String parentId = null;
        List parents = treeEvenManagerMappingHandler.getParents(GacelaMutableTreeNode.getModelClassName());
        if(GacelaMutableTreeNode!=null && parents!=null){
            
            GacelaMutableTreeNode auxParentTreeNode = (GacelaMutableTreeNode)GacelaMutableTreeNode.getParent();
            while(auxParentTreeNode!=null){
                if(parents.contains(auxParentTreeNode.getModelClassName())){
                    parentId = auxParentTreeNode.getModelId();
                    break;
                }else{
                    auxParentTreeNode = (GacelaMutableTreeNode)auxParentTreeNode.getParent();
                } 
            } 
        }
        return parentId;
        
        
    }
 
 

    
    /**
     * -Se busca si tiene algun nodo separador
     * @param target
     * @param GacelaMutableTreeNode 
     */
    private GacelaMutableTreeNode findFisicalParentInTree(GacelaMutableTreeNode parentTreeNode, String childModelClassName) {
        
        GacelaMutableTreeNode auxParentTreeNode = parentTreeNode;
        String parentModelClassName = parentTreeNode.getModelClassName(); 
          
        String separatorName = treeEvenManagerMappingHandler.getSeparatorNameToClassName(parentModelClassName, childModelClassName);
        if( StringUtils.isNotEmpty(separatorName)){
            //buscar entre los hijos del padre quien tiene este tipo
            Enumeration enumeration = auxParentTreeNode.children();
            while (enumeration.hasMoreElements()) { 
                GacelaMutableTreeNode object = (GacelaMutableTreeNode)enumeration.nextElement(); 
                if( separatorName.equals(object.getModelClassName())){
                   auxParentTreeNode = object;
                   break; 
                } 
            } 
        }
          
        return auxParentTreeNode;
        
    }

    
    /**
     * -copiar y pegar en el arbol
     * -los nodos hijos son procesados por metodos, por lo que
     * cada elemento a procesar ya viene con su estructura de arbol
     * SOLO FALTA PROCESAR EN QUE PARTE DEL PADRE REAL VAN PUESTOS,
     * POR LO QUE POR CADA NODO NUEVO, SE BUSCA EN EL TARGET SU
     * POSICION REAL
     * @param tree
     * @param parent
     * @param listado 
     */
    void finish_copy_paste(JTree tree, GacelaMutableTreeNode target, 
                                            List<GacelaMutableTreeNode> selectedElements) {
  
        if(selectedElements!=null && !selectedElements.isEmpty()){

             
            //dentro de una estructura puede tener padres diferentes porque
            //estan en separadores diferentes
            //GacelaMutableTreeNode realParentGacelaMutableTreeNode = null;
            GacelaMutableTreeNode oldGacelaMutableTreeNode = null; 
             
            //obteniendo los identificadores
            List<String> listModelIds = new ArrayList<>();
            for (int i = 0; i < selectedElements.size(); i++){

                oldGacelaMutableTreeNode = selectedElements.get(i);
                listModelIds.add(oldGacelaMutableTreeNode.getModelId());
            }
             
            //realParentGacelaMutableTreeNode = findFisicalParentInTree(target,oldGacelaMutableTreeNode.getModelClassName());

            //List<String> listNewModelIds = treeInfoHelper.copyPasteProcess(listModelIds, realParentGacelaMutableTreeNode); 
            CopyPasteResultBean copyPasteResultBean= treeInfoHelper.copyPasteProcess(listModelIds, target); 
 
            if(undoRedoManager != null && copyPasteResultBean!=null){
                
                //undoredo
                UndoRedoTreeCopyPasteBean  undoRedoTreeCopyPasteBean = new UndoRedoTreeCopyPasteBean(copyPasteResultBean.getListmodelObjectClonedIds());
               // String modelParentId = findModelParentIdFromTreeNode(target);
                undoRedoTreeCopyPasteBean.setModelParentId(target.getModelId());
                undoRedoTreeCopyPasteBean.setListDiagramIds(copyPasteResultBean.getListDiagramIds());
                undoRedoManager.insert(undoRedoTreeCopyPasteBean);
                
            }
 
            //((DefaultTreeModel )tree.getModel()).nodeStructureChanged(realParentGacelaMutableTreeNode);
            ((DefaultTreeModel )tree.getModel()).nodeStructureChanged(target);
            
            

             
        }        
    }

    /**
     * Dice si es un hijo inmediato.El childTreeNode, busca un padre con id
     * @param parentTreeNode
     * @param childTreeNode
     * @return 
     */
    private boolean isInmediateChild(GacelaMutableTreeNode parentTreeNode, GacelaMutableTreeNode childTreeNode) {
        boolean esHijoInmediato = false;
        
        esHijoInmediato = parentTreeNode.isNodeChild(childTreeNode);
        if(!esHijoInmediato){
            //verificar si el padre de childTreeNode es un separador
            GacelaMutableTreeNode parent = (GacelaMutableTreeNode)childTreeNode.getParent();
            if(parent.isSeparator()){
                //buscar al padre de este separador
                parent = (GacelaMutableTreeNode) parent.getParent();
                esHijoInmediato = parent!=null && parent.equals(parentTreeNode);
            }
        }
        
        
        return esHijoInmediato;
    }




    
  
    
}
