//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.07.20 a las 10:52:29 PM COT 
//


package com.gacelaenvironment.project;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="databaseConfigId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}serverName"/>
 *         &lt;element ref="{}urlServer"/>
 *         &lt;element ref="{}urlDataBase"/>
 *         &lt;element name="catalog" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="schema" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}driver"/>
 *         &lt;element ref="{}port"/>
 *         &lt;element name="user" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}jarPathName"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "id",
    "databaseConfigId",
    "serverName",
    "urlServer",
    "urlDataBase",
    "catalog",
    "schema",
    "driver",
    "port",
    "user",
    "password",
    "jarPathName"
})
@XmlRootElement(name = "DatabaseConnection")
public class DatabaseConnection {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String databaseConfigId;
    @XmlElement(required = true)
    protected String serverName;
    @XmlElement(required = true)
    protected String urlServer;
    @XmlElement(required = true)
    protected String urlDataBase;
    @XmlElement(required = true)
    protected String catalog;
    @XmlElement(required = true)
    protected String schema;
    @XmlElement(required = true)
    protected String driver;
    @XmlElement(required = true)
    protected String port;
    @XmlElement(required = true)
    protected String user;
    @XmlElement(required = true)
    protected String password;
    @XmlElement(required = true)
    protected String jarPathName;

    /**
     * Obtiene el valor de la propiedad id.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getId() {
        return id;
    }

    /**
     * Define el valor de la propiedad id.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setId(String value) {
        this.id = value;
    }

    /**
     * Obtiene el valor de la propiedad databaseConfigId.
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
     * Define el valor de la propiedad databaseConfigId.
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
     * Obtiene el valor de la propiedad serverName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServerName() {
        return serverName;
    }

    /**
     * Define el valor de la propiedad serverName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServerName(String value) {
        this.serverName = value;
    }

    /**
     * Obtiene el valor de la propiedad urlServer.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUrlServer() {
        return urlServer;
    }

    /**
     * Define el valor de la propiedad urlServer.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUrlServer(String value) {
        this.urlServer = value;
    }

    /**
     * Obtiene el valor de la propiedad urlDataBase.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUrlDataBase() {
        return urlDataBase;
    }

    /**
     * Define el valor de la propiedad urlDataBase.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUrlDataBase(String value) {
        this.urlDataBase = value;
    }

    /**
     * Obtiene el valor de la propiedad catalog.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCatalog() {
        return catalog;
    }

    /**
     * Define el valor de la propiedad catalog.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCatalog(String value) {
        this.catalog = value;
    }

    /**
     * Obtiene el valor de la propiedad schema.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSchema() {
        return schema;
    }

    /**
     * Define el valor de la propiedad schema.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSchema(String value) {
        this.schema = value;
    }

    /**
     * Obtiene el valor de la propiedad driver.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDriver() {
        return driver;
    }

    /**
     * Define el valor de la propiedad driver.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDriver(String value) {
        this.driver = value;
    }

    /**
     * Obtiene el valor de la propiedad port.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPort() {
        return port;
    }

    /**
     * Define el valor de la propiedad port.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPort(String value) {
        this.port = value;
    }

    /**
     * Obtiene el valor de la propiedad user.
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
     * Define el valor de la propiedad user.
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
     * Obtiene el valor de la propiedad password.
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
     * Define el valor de la propiedad password.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPassword(String value) {
        this.password = value;
    }

    /**
     * Obtiene el valor de la propiedad jarPathName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJarPathName() {
        return jarPathName;
    }

    /**
     * Define el valor de la propiedad jarPathName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJarPathName(String value) {
        this.jarPathName = value;
    }

}
