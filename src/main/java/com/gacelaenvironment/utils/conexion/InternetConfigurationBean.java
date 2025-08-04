/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.conexion;

/**
 *
 * @author Eduardo IT
 */
public class InternetConfigurationBean {
    
    private boolean noProxy;
    private boolean systemProxy;
    private boolean customProxy;
    private boolean authenticationRequired;
    private String proxyUrl;
    private String proxyPort;
    private String userName;
    private String password;

    
    public InternetConfigurationBean() {
    }

    
    
    public boolean isCustomProxy() {
        return customProxy;
    }

    public void setCustomProxy(boolean customProxy) {
        this.customProxy = customProxy;
    }

    public boolean isNoProxy() {
        return noProxy;
    }

    public void setNoProxy(boolean noProxy) {
        this.noProxy = noProxy;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProxyPort() {
        return proxyPort;
    }

    public void setProxyPort(String proxyPort) {
        this.proxyPort = proxyPort;
    }

    public String getProxyUrl() {
        return proxyUrl;
    }

    public void setProxyUrl(String proxyUrl) {
        this.proxyUrl = proxyUrl;
    }

    public boolean isSystemProxy() {
        return systemProxy;
    }

    public void setSystemProxy(boolean systemProxy) {
        this.systemProxy = systemProxy;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean isAuthenticationRequired() {
        return authenticationRequired;
    }

    public void setAuthenticationRequired(boolean authenticationRequired) {
        this.authenticationRequired = authenticationRequired;
    }
    
    
    
    
}
