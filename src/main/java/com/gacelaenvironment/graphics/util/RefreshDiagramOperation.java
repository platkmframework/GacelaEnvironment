/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.util;
 

/**
 *
 * @author Eduardo IT
 */
interface RefreshDiagramOperation {
    
    public void actualizarFiguraPorIdModelo(String modelId);
    
    public void refreshPanel();
    
    public void removeShapes();
    
    public void closePanel();
    
}
