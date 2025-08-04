/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.tree;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

/**
 *
 * @author zilber
 */
public abstract class TreeLoader {

    protected JTree tree;
    protected TreeNode rootNode;
    protected Map<String, TreeNode> mapTreeNodes;
    protected boolean rootVisible;

    public TreeLoader(JTree ptree, boolean pRootVisible) {
        this.tree = ptree;
        this.rootVisible = pRootVisible;
        mapTreeNodes = new HashMap<String, TreeNode>();
        defineRoot();
        defineTreeNodes();
        createTree();
    }

    public void defineRoot() {
    }

    public abstract void defineTreeNodes();

    private void createTree() {
        //inicializando el arbol
        DefaultTreeModel treeModel = (DefaultTreeModel) tree.getModel();
        if (treeModel.getRoot() != null) {
            ((DefaultMutableTreeNode) treeModel.getRoot()).removeAllChildren();
            treeModel.setRoot(null);
        }

        //Si no se define una raiz se pone una por defecto
        if (rootNode == null) {
            rootNode = new TreeNode(null, "Root");
        }
        //Adicionando los nodos
        Iterator it = mapTreeNodes.keySet().iterator();
        while (it.hasNext()) {
            rootNode.add(mapTreeNodes.get((String) it.next()));
        }

        treeModel.setRoot(rootNode);

        // Mostrar o no mostrar el nodo raiz del arbol
        tree.setRootVisible(rootVisible);

        // Listener para cuando se cambia la seleccion del arbol. Cualquier evento que cambie la seleccion pasa por este metodo
        tree.addTreeSelectionListener(
                new TreeSelectionListener() {

                    @Override
                    public void valueChanged(TreeSelectionEvent e) {
                        if (tree.getSelectionPath() != null
                                && tree.getSelectionPath().getLastPathComponent() != null) {
                            TreeNode treeNodeSelected = mapTreeNodes.get(((TreeNode) tree.getSelectionPath().getLastPathComponent()).getType());
                            treeNodeSelected.onSelectedNode();
                        }
                    }
                });
    }
}
