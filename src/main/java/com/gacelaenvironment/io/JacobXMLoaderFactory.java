/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.io;

/**
 *
 * @author Eduardo IT
 */
public class JacobXMLoaderFactory {
    
    
    private JacobXMLoaderI JacobXMLoader;
    
    private JacobXMLoaderFactory() {
        
      
            JacobXMLoader  = new JacobXMLoader();
           
     }   
    
    public static JacobXMLoaderFactory instance() {
        return JacobXMLoaderFactoryHolder.INSTANCE;
    }
    
    private static class JacobXMLoaderFactoryHolder {

        private static final JacobXMLoaderFactory INSTANCE = new JacobXMLoaderFactory();
    }
    
    
    public synchronized JacobXMLoaderI getJacobXMLoader(){
        return JacobXMLoader;
    }
    
}
