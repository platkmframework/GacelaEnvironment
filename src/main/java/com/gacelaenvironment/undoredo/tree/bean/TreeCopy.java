/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.undoredo.tree.bean;
 
public class TreeCopy implements ICopy{
	
	
    private int[] selectedRows;
    
    private boolean cute;

    public TreeCopy() {
    }

    public int[] getSelectedRows() {
        return selectedRows;
    }

    public void setSelectedRows(int[] selectedRows) {
        this.selectedRows = selectedRows;
    }

    public boolean isCute() {
        return cute;
    }

    public void setCute(boolean cute) {
        this.cute = cute;
    }

 
	
	

}
