/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;

/**
 * Usado para informacion global del usuario que sea necesaria utlizar\
 * dentor de los diferentes proyectos de gacela.
 * 
 * @author Eduardo IT
 */
public class GlobalUserInformation {
   
     
    public static String C_REPOSITORY_CONTEXT_CUSTOM  = "REPOSITORY_CONTEXT_CUSTOM";
    public static String C_REPOSITORY_CONTEXT_PROJECT = "REPOSITORY_CONTEXT_PROJECT";
    
    private String userName = null;
    
    private String repositoryContext = null;
    
    private GlobalUserInformation() {
    }
    
    public static GlobalUserInformation getInstance() {
        return GlobalUserInformationHolder.INSTANCE;
    }
    
    private static class GlobalUserInformationHolder {

        private static final GlobalUserInformation INSTANCE = new GlobalUserInformation();
    }
 
    
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRepositoryContext() {
        return repositoryContext;
    }

    public void setRepositoryContext(String repositoryContext) {
        this.repositoryContext = repositoryContext;
    }
    
    
    
}
