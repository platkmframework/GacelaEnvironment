/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

 
package com.gacelaenvironment.utils.desktop.tree.checkbox;

import com.gacelaenvironment.utils.desktop.tree.file.BasicFileTreeNode;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;

/**
 *
 * @author Eduardo IT
 */
public class CheckFileTreeManager extends MouseAdapter implements TreeSelectionListener{ 
    private final CheckTreeSelectionModel selectionModel; 
    private final JTree tree; 
    int hotspot = new JCheckBox().getPreferredSize().width; 
 
    public CheckFileTreeManager(JTree tree){ 
        this.tree = tree; 
        selectionModel = new CheckTreeSelectionModel(tree.getModel()); 
        tree.setCellRenderer(new CheckTreeCellRenderer(tree.getCellRenderer(), selectionModel)); 
        tree.addMouseListener(this); 
        selectionModel.addTreeSelectionListener(this); 
    } 
 
    @Override
    public void mouseClicked(MouseEvent me){ 
        TreePath path = tree.getPathForLocation(me.getX(), me.getY()); 
        if(path==null) 
            return; 
        if(me.getX()>tree.getPathBounds(path).x+hotspot) 
            return; 
 
        boolean selected = selectionModel.isPathSelected(path, true); 
        selectionModel.removeTreeSelectionListener(this); 
 
        try{ 
            if(selected) 
                selectionModel.removeSelectionPath(path); 
            else 
                selectionModel.addSelectionPath(path); 
        } finally{ 
            selectionModel.addTreeSelectionListener(this); 
            tree.treeDidChange(); 
        } 
    } 
 
    public CheckTreeSelectionModel getSelectionModel(){ 
        return selectionModel; 
    } 
 
    @Override
    public void valueChanged(TreeSelectionEvent e){ 
        tree.treeDidChange(); 
    }

    public void refreshSelection(List<String> punSelectedGenerationIds) {
        BasicFileTreeNode templateTreeNode = (BasicFileTreeNode)tree.getModel().getRoot();
        
           Enumeration children = templateTreeNode.children();
           if(children!=null){
               while (children.hasMoreElements()) {
                   BasicFileTreeNode generationChildTreeNode = (BasicFileTreeNode)children.nextElement();
                    childSelected(generationChildTreeNode,punSelectedGenerationIds);

               }
           }
    }
    
    
    
    public void selectAll() {
        
       BasicFileTreeNode templateTreeNode = (BasicFileTreeNode)tree.getModel().getRoot();
        
       Enumeration children = templateTreeNode.children();
       if(children!=null){
           while (children.hasMoreElements()) {
               BasicFileTreeNode generationChildTreeNode = (BasicFileTreeNode)children.nextElement();
                childSelected(generationChildTreeNode,null);

           }
       }
    }    

    private void childSelected(BasicFileTreeNode generationChildTreeNode, List<String> punSelectedGenerationIds) {
        
        if(generationChildTreeNode.isFileNode() 
                    && (punSelectedGenerationIds==null ||( !punSelectedGenerationIds.contains(generationChildTreeNode.getId())))){
            selectionModel.addSelectionPath(new TreePath(generationChildTreeNode.getPath()));
        }
        
        Enumeration children = generationChildTreeNode.children();
        if(children!=null){
           while (children.hasMoreElements()) {
               BasicFileTreeNode generationChildTreeNode1 = (BasicFileTreeNode)children.nextElement();
                childSelected(generationChildTreeNode1,punSelectedGenerationIds);

           }
       }
        
    }
    
    
    public List<BasicFileTreeNode> getSelecteds(){
        
        List<BasicFileTreeNode> listSelecteds = new ArrayList<>();
        
        BasicFileTreeNode templateTreeNode = (BasicFileTreeNode)tree.getModel().getRoot();

        Enumeration children = templateTreeNode.children();
        if(children != null){
           while (children.hasMoreElements()) {
               BasicFileTreeNode generationChildTreeNode = (BasicFileTreeNode)children.nextElement();
               _searchSelecteds(generationChildTreeNode, listSelecteds);

           }
        }  
        
        return listSelecteds;
    }
    
    private void _searchSelecteds(BasicFileTreeNode generationChildTreeNode,List<BasicFileTreeNode>listSelecteds ){
    
        if(generationChildTreeNode.isFileNode() && generationChildTreeNode.isSelected()){
            listSelecteds.add(generationChildTreeNode);
        } 
        Enumeration children = generationChildTreeNode.children();
       if(children!=null){
           while (children.hasMoreElements()) {
               BasicFileTreeNode generationChildTreeNode1 = (BasicFileTreeNode)children.nextElement();
                _searchSelecteds(generationChildTreeNode1,listSelecteds);

           }
       }    
    
    
    }
}