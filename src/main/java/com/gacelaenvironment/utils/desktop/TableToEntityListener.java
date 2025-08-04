/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.utils.desktop;

/**
 *
 * @author Eduardo IT
 */
public interface TableToEntityListener {

    public void interruption();

    public void setInformation(String info);

    public void setIndeterminate(boolean inDeterm);
    public void setMax(int max);
    public void setProgress(int progress);

}
