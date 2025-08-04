/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.desktop.tree;

import com.gacelaenvironment.utils.desktop.tree.TreeLoader;
import javax.swing.tree.DefaultMutableTreeNode;

public class TreeNode extends DefaultMutableTreeNode {

    private String type;
    private String label;
    private TreeLoader treeLoader;

    public TreeNode(String tipoEntrada, String label) {
        this.type = tipoEntrada;
        this.label = label;
    }

    public TreeNode(String tipoEntrada, String label, TreeLoader treeLoader) {
        this.type = tipoEntrada;
        this.label = label;
        this.treeLoader = treeLoader;
    }

    public void onSelectedNode() {
    }

    public String getType() {
        return type;
    }

    public void setType(String tipoEntrada) {
        this.type = tipoEntrada;
    }

    @Override
    public String toString() {
        return label;
    }

    /**
     * @return the treeLoader
     */
    public TreeLoader getTreeLoader() {
        return treeLoader;
    }

    /**
     * @param treeLoader the treeLoader to set
     */
    public void setTreeLoader(TreeLoader treeLoader) {
        this.treeLoader = treeLoader;
    }
}
