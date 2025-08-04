/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.list;

/**
 *
 * @author Eduardo IT
 */
public interface IObjectVO {
 
    
    public String getAction();

    public void setAction(String action);
    
    public void setDeleteAction();
    
    public void setNewAction();
      
    public void setUpdateAction();
    
    public boolean isNewAction();
     
    public boolean isDeleteAction();
    
    public boolean isUpdateAction();
}
