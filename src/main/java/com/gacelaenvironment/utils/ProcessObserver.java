/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;

import com.gacelaenvironment.utils.desktop.TableToEntityListener;

/**
 * Se usa en aquellos procesos que demoran o pueden demorar.
 * La clase q implemente esta interface se encargara de procesar
 * la informacio hacia un logs, ventana o cualquier otro mecanismo
 * @author Eduardo IT
 */
public interface ProcessObserver extends TableToEntityListener {
 
    
    public void setAuxInformation(String info);
    
    public void setConcatAuxInformation(String info);
    
    public boolean wasCanceled();

    public void setProcessCanceled(boolean b);

    public void setVisible(boolean b);
    
}
