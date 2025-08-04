/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
package com.gacelaenvironment.project.vo;

import com.gacelaenvironment.utils.list.NameVO;
 
 
public class DatabaseConnectionVO extends NameVO{
 
    protected String databaseConfigId;
    protected String serverName;
    protected String urlServer;
    protected String urlDataBase;
    protected String driver;
    protected String port; 
    protected String user;
    protected String password;
    protected String catalog;
    protected String schema;
    protected String jarPathName;
    protected String urlId;
    protected String connectionInfoId;
    

    /**
     * Gets the value of the databaseConfigId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDatabaseConfigId() {
        return databaseConfigId;
    }

    /**
     * Sets the value of the databaseConfigId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDatabaseConfigId(String value) {
        this.databaseConfigId = value;
    }
 
 
    /**
     * Gets the value of the user property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Sets the value of the user property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Gets the value of the password property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the value of the password property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPassword(String value) {
        this.password = value;
    }

    public String getCatalog() {
        return catalog;
    }

    public void setCatalog(String catalog) {
        this.catalog = catalog;
    }

    public String getSchema() {
        return schema;
    }

    public void setSchema(String schema) {
        this.schema = schema;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public String getUrlServer() {
        return urlServer;
    }

    public void setUrlServer(String urlServer) {
        this.urlServer = urlServer;
    }

    public String getUrlDataBase() {
        return urlDataBase;
    }

    public void setUrlDataBase(String urlDataBase) {
        this.urlDataBase = urlDataBase;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getJarPathName() {
        return jarPathName;
    }

    public void setJarPathName(String jarPathName) {
        this.jarPathName = jarPathName;
    }

    public String getUrlId() {
       return this.urlId;
    }

    public String getConnectionInfoId() {
        return this.connectionInfoId;
    }

    public void setConnectionInfoId(String connectionInfoId) {
        this.connectionInfoId = connectionInfoId;
    }

    public void setUrlId(String urlId) {
        this.urlId = urlId;
    }
    
    
    

}
