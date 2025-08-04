/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

 
package com.gacelaenvironment.undoredo.tree;

import java.util.ArrayList;
import java.util.List;
import javax.swing.tree.DefaultMutableTreeNode;

/**
 *
 * @author Eduardo IT
 */
public class TranferInfoBean {
    
    private int tipo = 0;
    List<DefaultMutableTreeNode> tranferNodeList; 

    public TranferInfoBean() { 
        this.tranferNodeList = new ArrayList<DefaultMutableTreeNode>(); 
    }

    public List<DefaultMutableTreeNode> getTranferNodeList() {
        return tranferNodeList;
    }

    public void setTranferNodeList(List<DefaultMutableTreeNode> tranferNodeList) {
        this.tranferNodeList = tranferNodeList;
    }
     

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }
    
    
    
}
