/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.undoredo.tree.bean;

import java.util.List;

public class DiagramCopy implements ICopy{
	 
	List<Object> diagramElementList;

	public DiagramCopy(List<Object> diagramElementList) {
		super();
		this.diagramElementList = diagramElementList;
	}

	public List<Object> getDiagramElementList() {
		return diagramElementList;
	}

	public void setDiagramElementList(List<Object> diagramElementList) {
		this.diagramElementList = diagramElementList;
	}
	
	
	
	

}
