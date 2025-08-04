//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2018.11.26 a las 11:57:18 PM CST 
//


package com.gacelaenvironment.repository.database;

import java.util.ArrayList;
import java.util.List;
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
 *         &lt;element ref="{}id"/>
 *         &lt;element ref="{}name"/>
 *         &lt;element ref="{}description"/>
 *         &lt;element ref="{}inheritanceDiscriminatorDataType"/>
 *         &lt;element ref="{}DbMapping" maxOccurs="unbounded"/>
 *         &lt;element ref="{}jarFileName"/>
 *         &lt;element name="relativeJarPath" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element ref="{}connectionInfo" maxOccurs="unbounded"/>
 *         &lt;element ref="{}DatabaseLanguageMapping" maxOccurs="unbounded"/>
 *         &lt;element ref="{}solutionServerURL"/>
 *         &lt;element ref="{}solutionDatabaseURL"/>
 *         &lt;element ref="{}solutionDriver"/>
 *         &lt;element ref="{}solutionDefaultPort"/>
 *         &lt;element ref="{}solutionScriptClassName"/>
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
    "name",
    "description",
    "inheritanceDiscriminatorDataType",
    "dbMapping",
    "jarFileName",
    "relativeJarPath",
    "connectionInfo",
    "databaseLanguageMapping",
    "solutionServerURL",
    "solutionDatabaseURL",
    "solutionDriver",
    "solutionDefaultPort",
    "solutionScriptClassName"
})
@XmlRootElement(name = "DataBaseConfig")
public class DataBaseConfig {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String description;
    @XmlElement(required = true)
    protected String inheritanceDiscriminatorDataType;
    @XmlElement(name = "DbMapping", required = true)
    protected List<DbMapping> dbMapping;
    @XmlElement(required = true)
    protected String jarFileName;
    protected boolean relativeJarPath;
    @XmlElement(required = true)
    protected List<ConnectionInfo> connectionInfo;
    @XmlElement(name = "DatabaseLanguageMapping", required = true)
    protected List<DatabaseLanguageMapping> databaseLanguageMapping;
    @XmlElement(required = true)
    protected String solutionServerURL;
    @XmlElement(required = true)
    protected String solutionDatabaseURL;
    @XmlElement(required = true)
    protected String solutionDriver;
    @XmlElement(required = true)
    protected String solutionDefaultPort;
    @XmlElement(required = true)
    protected String solutionScriptClassName;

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
     * Obtiene el valor de la propiedad name.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Define el valor de la propiedad name.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Obtiene el valor de la propiedad description.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Define el valor de la propiedad description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Obtiene el valor de la propiedad inheritanceDiscriminatorDataType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInheritanceDiscriminatorDataType() {
        return inheritanceDiscriminatorDataType;
    }

    /**
     * Define el valor de la propiedad inheritanceDiscriminatorDataType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInheritanceDiscriminatorDataType(String value) {
        this.inheritanceDiscriminatorDataType = value;
    }

    /**
     * Gets the value of the dbMapping property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dbMapping property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDbMapping().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DbMapping }
     * 
     * 
     */
    public List<DbMapping> getDbMapping() {
        if (dbMapping == null) {
            dbMapping = new ArrayList<DbMapping>();
        }
        return this.dbMapping;
    }

    /**
     * Obtiene el valor de la propiedad jarFileName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJarFileName() {
        return jarFileName;
    }

    /**
     * Define el valor de la propiedad jarFileName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJarFileName(String value) {
        this.jarFileName = value;
    }

    /**
     * Obtiene el valor de la propiedad relativeJarPath.
     * 
     */
    public boolean isRelativeJarPath() {
        return relativeJarPath;
    }

    /**
     * Define el valor de la propiedad relativeJarPath.
     * 
     */
    public void setRelativeJarPath(boolean value) {
        this.relativeJarPath = value;
    }

    /**
     * Gets the value of the connectionInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the connectionInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getConnectionInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConnectionInfo }
     * 
     * 
     */
    public List<ConnectionInfo> getConnectionInfo() {
        if (connectionInfo == null) {
            connectionInfo = new ArrayList<ConnectionInfo>();
        }
        return this.connectionInfo;
    }

    /**
     * Gets the value of the databaseLanguageMapping property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the databaseLanguageMapping property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDatabaseLanguageMapping().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DatabaseLanguageMapping }
     * 
     * 
     */
    public List<DatabaseLanguageMapping> getDatabaseLanguageMapping() {
        if (databaseLanguageMapping == null) {
            databaseLanguageMapping = new ArrayList<DatabaseLanguageMapping>();
        }
        return this.databaseLanguageMapping;
    }

    /**
     * Obtiene el valor de la propiedad solutionServerURL.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionServerURL() {
        return solutionServerURL;
    }

    /**
     * Define el valor de la propiedad solutionServerURL.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionServerURL(String value) {
        this.solutionServerURL = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionDatabaseURL.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionDatabaseURL() {
        return solutionDatabaseURL;
    }

    /**
     * Define el valor de la propiedad solutionDatabaseURL.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionDatabaseURL(String value) {
        this.solutionDatabaseURL = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionDriver.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionDriver() {
        return solutionDriver;
    }

    /**
     * Define el valor de la propiedad solutionDriver.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionDriver(String value) {
        this.solutionDriver = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionDefaultPort.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionDefaultPort() {
        return solutionDefaultPort;
    }

    /**
     * Define el valor de la propiedad solutionDefaultPort.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionDefaultPort(String value) {
        this.solutionDefaultPort = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionScriptClassName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionScriptClassName() {
        return solutionScriptClassName;
    }

    /**
     * Define el valor de la propiedad solutionScriptClassName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionScriptClassName(String value) {
        this.solutionScriptClassName = value;
    }

}
