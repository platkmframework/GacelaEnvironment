/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.diagram;

/**
 *
 * @author Eduardo IT
 */
public interface DiagramEditEventPanelI {

    public boolean copy();

    public boolean paste();

    public void delete();
    
    public void removeFromModelObject();

    public void newModelObjectPaste();

    public boolean isAnyDiagramElementSelected();

    public boolean isAnyDiagramElementReadyToPaste();
    
}
