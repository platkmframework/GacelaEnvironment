/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop;

import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

/**
 *
 * @author Eduardo IT
 */
    public class CustomDefaultTreeModel extends DefaultTreeModel{

    private  JTree treeSources;
    private Comparator comparator;
    
        public CustomDefaultTreeModel(TreeNode root, boolean asksAllowsChildren, JTree treeSources) {
            super(root, asksAllowsChildren);
            this.treeSources = treeSources;
        }

        public CustomDefaultTreeModel(TreeNode root) {
            super(root);
        }


        @Override
        public void nodeStructureChanged(TreeNode node) {
            if(node!=null){
                //obtener todos los nodos expandidos
                List<TreePath> list = getAllExpandedNodes((DefaultMutableTreeNode)node);
                super.nodeStructureChanged(node);
                if(node instanceof GacelaMutableTreeNode && comparator!=null){
                    ((GacelaMutableTreeNode)node).sort(comparator); 
                }
                super.nodeStructureChanged(node);
                
                //expandirlos nuevamenet
                for (int i = 0; i < list.size(); i++) {
                    TreePath object = list.get(i);
                    treeSources.expandPath(object);
                    
                }
            }
        }
        
        
        /**
         * 
         * @param node
         * @return 
         */
        protected List<TreePath> getAllExpandedNodes(DefaultMutableTreeNode node){
          
            List<TreePath> list = new ArrayList<TreePath>();
            TreePath treePath = new TreePath(node.getPath());
            if(treeSources.isExpanded(treePath)){
                list.add(treePath);
                Enumeration enumeration = node.children();
                while (enumeration.hasMoreElements()) {
                    TreeNode treeNodeChild = (TreeNode)enumeration.nextElement();
                    list.addAll(getAllExpandedNodes((DefaultMutableTreeNode)treeNodeChild)); 
                }
            }
            
            return list;
        
        }

    public void setComparator(Comparator comparator) {
        this.comparator = comparator;
    }
    
        
    }
