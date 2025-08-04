/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.undoredo.tree;

import com.gacelaenvironment.utils.desktop.EditEventManagerI;
import com.gacelaenvironment.model.tree.xml.TreeEvenManagerMappingHandler;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.undoredo.diagram.DiagramEditEventPanelI;
import com.gacelaenvironment.undoredo.tree.bean.ICopy;
import com.gacelaenvironment.undoredo.tree.bean.TreeCopy; 
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTabbedPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;
 

/**
 * Metodos de copiar, pegar, eliminar del arbol
 * @author Eduardo IT
 */
public class EditEventManager  implements EditEventManagerI{
	
    private static final String C_SELECTED_CONTAINER_TREE = "T";

    private static final String C_SELECTED_CONTAINER_DIAGRAM = "D";
    
    
    private static EditEventManager editEventManager;
    
    private TreeEvenManagerMappingHandler treeEvenManagerMappingHandler;
	
    //T:Tree, D:Diagram
    String selectedContainer = "";

    private ICopy copy;

    private TreeCopy treeCopy;
 
    private boolean cortarPegarHabilitado = false;
    private TreeEventManagerHandler treeEventManagerHandler;
    //private JTree tree;
    private JTabbedPane diagramTabbedPane;
    private String treeId;
     
	
    private EditEventManager(){
        
    }
    
    public static EditEventManager instance(){
        
        if(editEventManager==null){
            editEventManager = new EditEventManager();
        }
        
        return editEventManager;
    }
    
    public void init(TreeEventManagerHandler ptreeEventManagerHandler, 
                                    //JTree tree,
                                    JTabbedPane tabDiagram, TreeEvenManagerMappingHandler treeEvenManagerMappingHandler ){
        
        treeCopy = new TreeCopy();
        treeEventManagerHandler = ptreeEventManagerHandler;
       // this.tree = tree;
        this.diagramTabbedPane = tabDiagram;
        this.treeEvenManagerMappingHandler = treeEvenManagerMappingHandler;
    
    
    }
 
	
    /**
     * informa que algun elemento del diagrama
     * esta marcado
     */
    @Override
    public void setDiagramSelected(){
            this.selectedContainer = C_SELECTED_CONTAINER_DIAGRAM;
            this.treeId = null;
    }
	
	
    @Override
    public void setTreeSelected(String treeId){
            this.selectedContainer = C_SELECTED_CONTAINER_TREE;
            this.treeId = treeId;
    }

    @Override
    public boolean isDiagramContainerSelected(){
        return C_SELECTED_CONTAINER_DIAGRAM.equals(this.selectedContainer);
    }
        
    @Override
    public boolean isTreeSelected(){
        return C_SELECTED_CONTAINER_TREE.equals(this.selectedContainer);
    }        

    @Override
    public boolean isEnabledPaste(){
        return (isDiagramContainerSelected() && isAnyDiagramElementReadyToPaste()) ||
                (isTreeSelected() && (this.copy!=null  ));
    }
	
	
    @Override
    public boolean setCopy(){

        boolean ok = false;
        
        if(isTreeSelected()){
            JTree tree = treeEvenManagerMappingHandler.getJTree(this.treeId);
            if(tree!=null && tree.getSelectionCount()>0){
                selectedContainer = C_SELECTED_CONTAINER_TREE; 
                releaseCute();
                treeCopy.setSelectedRows(tree.getSelectionRows());
                treeCopy.setCute(false);
                this.copy = treeCopy;
                ok = true;
            } 
            
        }else if(isDiagramContainerSelected()){
            
            DiagramEditEventPanelI diagramEditEventPanel =  currenDiagram();
            if(diagramEditEventPanel!=null){
                ok = diagramEditEventPanel.copy();
            }
             
        }
        
        return ok;

    }
    
    
    private DiagramEditEventPanelI currenDiagram(){
    
        DiagramEditEventPanelI diagramEditEventPanel  = null;
        
        if (diagramTabbedPane!=null && diagramTabbedPane.getSelectedIndex()>-1 && diagramTabbedPane.getComponentAt(diagramTabbedPane.getSelectedIndex()) instanceof DiagramEditEventPanelI) {
            diagramEditEventPanel  = (DiagramEditEventPanelI)diagramTabbedPane.getComponentAt(diagramTabbedPane.getSelectedIndex());
        }
        
        return diagramEditEventPanel;
        
    }
        
    /**
     * se utiliza:
     * 1-cdo se hace copy y la operacion anterior fue un cute
     * 2-cdo se ejecuta la opcion undo cut
     * 3-cdo el foco es para el diagrama
 
     */
    @Override
    public void releaseCute(){
        this.copy = null;
        
//        if(treeCopy.isCute() && treeCopy.getSelectedRows()!=null){
//            for(int i = 0; i < treeCopy.getSelectedRows().length; i++) {
//                TreePath path = tree.getPathForRow(treeCopy.getSelectedRows()[i]);
//                GacelaMutableTreeNode treeNode = (GacelaMutableTreeNode)path.getLastPathComponent();
//                //treeNode.setCuted(false);
//                //((DefaultTreeModel )tree.getModel()).nodeStructureChanged(treeNode);   
//            }
//        }
    }
	
    @Override
    public boolean processPaste(){

        boolean ok = false;
        
        if(isTreeSelected()){
            JTree tree = treeEvenManagerMappingHandler.getJTree(this.treeId);
            if(tree.getSelectionPath()!=null && copy instanceof TreeCopy && ((TreeCopy)copy).getSelectedRows().length>0){

                TreePath treePath = tree.getSelectionPath();
                GacelaMutableTreeNode parent = (GacelaMutableTreeNode)treePath.getLastPathComponent();

                List<GacelaMutableTreeNode> listado = new ArrayList<>();
        
                for(int i = 0; i < ((TreeCopy)copy).getSelectedRows().length; i++) {
                    TreePath path = tree.getPathForRow(((TreeCopy)copy).getSelectedRows()[i]);
                    if(path!=null){
                        GacelaMutableTreeNode next = (GacelaMutableTreeNode)path.getLastPathComponent();
                        listado.add(next);
                    }
                }
                 
                //cortar y pegar
                if(((TreeCopy)copy).isCute()){
                    if(treeEventManagerHandler.canStar_DragDrop(parent, listado)){
                        treeEventManagerHandler.finish_drag_drop(parent, listado);
                        releaseCute();
                        ok=true;
                    }
                }else{
                    //copiar y pegar
                    if(treeEventManagerHandler.canStar_CopyPaste(parent, listado)){
                        treeEventManagerHandler.finish_copy_paste(tree, parent, listado);
                        ok=true;
                    }
                }
                 
            }
        
        }else if(isDiagramContainerSelected()){
    
            DiagramEditEventPanelI diagramEditEventPanel =  currenDiagram();
            if(diagramEditEventPanel!=null){
                ok = diagramEditEventPanel.paste();
            }            
            
        }
        
        return ok;
    }
        
    @Override
    public void processNewModelObjectPaste() {
        
        if(isDiagramContainerSelected()){
            DiagramEditEventPanelI diagramEditEventPanel =  currenDiagram();
            if(diagramEditEventPanel!=null){
                diagramEditEventPanel.newModelObjectPaste();
            }   
        }
        
    }
        
    @Override
    public List<String> delete(){
        
        List<String> removedOpenedDiagramList = null;
        
        if(isTreeSelected()){
            JTree tree = treeEvenManagerMappingHandler.getJTree(this.treeId);
            int[] delete  = tree.getSelectionRows();

            if(delete!=null){
            
                List<GacelaMutableTreeNode> listado = new ArrayList<>();

                for(int i = 0; i < delete.length; i++) {
                    TreePath path = tree.getPathForRow(delete[i]);
                    GacelaMutableTreeNode next = (GacelaMutableTreeNode)path.getLastPathComponent();
                    listado.add(next);
                }

                if(treeEventManagerHandler.can_delete(listado)){
                    removedOpenedDiagramList = treeEventManagerHandler.finishRemove(listado);
                }

            }
            
        }else if(isDiagramContainerSelected()){
            DiagramEditEventPanelI diagramEditEventPanel =  currenDiagram();
            if(diagramEditEventPanel!=null){
                 diagramEditEventPanel.delete();
            }  
        } 
        
        return removedOpenedDiagramList;
        //basicTreeEvenManager.delete(tree);
    
    }
        
        
    @Override
    public boolean cortar(){
        boolean ok = false;
        setCopy();

        if(isTreeSelected()){
            JTree tree = treeEvenManagerMappingHandler.getJTree(this.treeId);
            if(tree!=null && tree.getSelectionCount()>0){
                selectedContainer = C_SELECTED_CONTAINER_TREE; 
                releaseCute();
                treeCopy.setSelectedRows(tree.getSelectionRows());
                treeCopy.setCute(true);
                this.copy = treeCopy;
                ok = true;
            }  
            
        }
        return ok;
    }
        
//        
//    public void setCopy(Object diagram){
//
//    }
//
//    public void processPaste(Object diagram ){
//
//
//    }
//        
//    public void delete(Object diagram){
//
//
//    }
//
//    public void cortar(Object diagram){
//    }

    @Override
    public boolean isCortarPegarHabilitado() {
        return cortarPegarHabilitado;
    }

    @Override
    public void setCortarPegarHabilitado(boolean cortarPegarHabilitado) {
        this.cortarPegarHabilitado = cortarPegarHabilitado;
    }

    @Override
    public boolean isAnyDiagramElementSelected() {
        
        DiagramEditEventPanelI diagramEditEventPanel  = currenDiagram();
        if(diagramEditEventPanel!=null){
            return diagramEditEventPanel.isAnyDiagramElementSelected();
        }
        
        return false;
        
    }

    @Override
    public void reset() {
        this.selectedContainer = "";
        this.copy = null;
        this.treeId = null;
    }

    @Override
    public boolean isEnabledCut() {
        return isTreeSelected();
    }

    @Override
    public boolean isEnabledCopy() {
        JTree tree = treeEvenManagerMappingHandler.getJTree(this.treeId);
        return (isDiagramContainerSelected() && isAnyDiagramElementSelected()) ||
                (isTreeSelected() && (tree.getSelectionCount()>0 ));
    
    }

    @Override
    public boolean isEnabledRemove() {
        return isEnabledCopy();
    }

    private boolean isAnyDiagramElementReadyToPaste() {
        DiagramEditEventPanelI diagramEditEventPanel  = currenDiagram();
        if(diagramEditEventPanel!=null){
            return diagramEditEventPanel.isAnyDiagramElementReadyToPaste();
        }
        
        return false;
    }

    @Override
    public boolean isEnabledRemoveFromDiagram() {
        return (isDiagramContainerSelected() && isAnyDiagramElementSelected());
    }

    @Override
    public boolean isEnableDiagramPaste() {
       return (isDiagramContainerSelected() && isAnyDiagramElementReadyToPaste());
    }

    @Override
    public void deleteInDiagramFromModel() {
        DiagramEditEventPanelI diagramEditEventPanel  = currenDiagram();
        if(diagramEditEventPanel!=null){
              diagramEditEventPanel.removeFromModelObject();
        }
    }

    public String getTreeId() {
        return treeId;
    }



   
    
}
