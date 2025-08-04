//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.01.03 a las 06:22:54 PM COT 
//


package com.gacelaenvironment.repository.solutions;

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
 *         &lt;element ref="{}type"/>
 *         &lt;element ref="{}enable"/>
 *         &lt;element ref="{}processTypeClass"/>
 *         &lt;element ref="{}templateFileName"/>
 *         &lt;element ref="{}fileExtension"/>
 *         &lt;element ref="{}templateClassName"/>
 *         &lt;element ref="{}classExtension"/>
 *         &lt;element ref="{}detailDesignType"/>
 *         &lt;element name="fileNameExt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="classFileNameExt" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    "type",
    "enable",
    "processTypeClass",
    "templateFileName",
    "fileExtension",
    "templateClassName",
    "classExtension",
    "detailDesignType",
    "fileNameExt",
    "classFileNameExt"
})
@XmlRootElement(name = "PageConfig")
public class PageConfig {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String type;
    protected boolean enable;
    @XmlElement(required = true)
    protected String processTypeClass;
    @XmlElement(required = true)
    protected String templateFileName;
    @XmlElement(required = true)
    protected String fileExtension;
    @XmlElement(required = true)
    protected String templateClassName;
    @XmlElement(required = true)
    protected String classExtension;
    @XmlElement(required = true)
    protected String detailDesignType;
    @XmlElement(required = true)
    protected String fileNameExt;
    @XmlElement(required = true)
    protected String classFileNameExt;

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
     * Obtiene el valor de la propiedad type.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Define el valor de la propiedad type.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Obtiene el valor de la propiedad enable.
     * 
     */
    public boolean isEnable() {
        return enable;
    }

    /**
     * Define el valor de la propiedad enable.
     * 
     */
    public void setEnable(boolean value) {
        this.enable = value;
    }

    /**
     * Obtiene el valor de la propiedad processTypeClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProcessTypeClass() {
        return processTypeClass;
    }

    /**
     * Define el valor de la propiedad processTypeClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProcessTypeClass(String value) {
        this.processTypeClass = value;
    }

    /**
     * Obtiene el valor de la propiedad templateFileName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTemplateFileName() {
        return templateFileName;
    }

    /**
     * Define el valor de la propiedad templateFileName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTemplateFileName(String value) {
        this.templateFileName = value;
    }

    /**
     * Obtiene el valor de la propiedad fileExtension.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFileExtension() {
        return fileExtension;
    }

    /**
     * Define el valor de la propiedad fileExtension.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFileExtension(String value) {
        this.fileExtension = value;
    }

    /**
     * Obtiene el valor de la propiedad templateClassName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTemplateClassName() {
        return templateClassName;
    }

    /**
     * Define el valor de la propiedad templateClassName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTemplateClassName(String value) {
        this.templateClassName = value;
    }

    /**
     * Obtiene el valor de la propiedad classExtension.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClassExtension() {
        return classExtension;
    }

    /**
     * Define el valor de la propiedad classExtension.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClassExtension(String value) {
        this.classExtension = value;
    }

    /**
     * Obtiene el valor de la propiedad detailDesignType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDetailDesignType() {
        return detailDesignType;
    }

    /**
     * Define el valor de la propiedad detailDesignType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDetailDesignType(String value) {
        this.detailDesignType = value;
    }

    /**
     * Obtiene el valor de la propiedad fileNameExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFileNameExt() {
        return fileNameExt;
    }

    /**
     * Define el valor de la propiedad fileNameExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFileNameExt(String value) {
        this.fileNameExt = value;
    }

    /**
     * Obtiene el valor de la propiedad classFileNameExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClassFileNameExt() {
        return classFileNameExt;
    }

    /**
     * Define el valor de la propiedad classFileNameExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClassFileNameExt(String value) {
        this.classFileNameExt = value;
    }

}
