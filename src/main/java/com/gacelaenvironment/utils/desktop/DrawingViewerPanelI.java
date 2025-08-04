/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop;
 
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public interface DrawingViewerPanelI  {
 
    
    public void clean();
     
    public void drawViewer(List shapes, double mainWidth, double mainHeight);
      
    
}
