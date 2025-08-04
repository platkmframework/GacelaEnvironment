//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.01.03 a las 06:22:54 PM COT 
//


package com.gacelaenvironment.repository.solutions;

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
 *         &lt;element ref="{}folderName"/>
 *         &lt;element ref="{}toSolutionUserProjectFolder"/>
 *         &lt;element ref="{}style"/>
 *         &lt;element ref="{}treeFolder"/>
 *         &lt;element ref="{}sourceFolder"/>
 *         &lt;element ref="{}ModelClassesAssociated" maxOccurs="unbounded"/>
 *         &lt;element ref="{}type"/>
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
    "folderName",
    "toSolutionUserProjectFolder",
    "style",
    "treeFolder",
    "sourceFolder",
    "modelClassesAssociated",
    "type"
})
@XmlRootElement(name = "applicationCreateFolder")
public class ApplicationCreateFolder {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String folderName;
    @XmlElement(required = true)
    protected String toSolutionUserProjectFolder;
    @XmlElement(required = true)
    protected String style;
    protected boolean treeFolder;
    protected boolean sourceFolder;
    @XmlElement(name = "ModelClassesAssociated", required = true)
    protected List<String> modelClassesAssociated;
    @XmlElement(required = true)
    protected String type;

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
     * Obtiene el valor de la propiedad folderName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFolderName() {
        return folderName;
    }

    /**
     * Define el valor de la propiedad folderName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFolderName(String value) {
        this.folderName = value;
    }

    /**
     * Obtiene el valor de la propiedad toSolutionUserProjectFolder.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getToSolutionUserProjectFolder() {
        return toSolutionUserProjectFolder;
    }

    /**
     * Define el valor de la propiedad toSolutionUserProjectFolder.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setToSolutionUserProjectFolder(String value) {
        this.toSolutionUserProjectFolder = value;
    }

    /**
     * Obtiene el valor de la propiedad style.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStyle() {
        return style;
    }

    /**
     * Define el valor de la propiedad style.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStyle(String value) {
        this.style = value;
    }

    /**
     * Obtiene el valor de la propiedad treeFolder.
     * 
     */
    public boolean isTreeFolder() {
        return treeFolder;
    }

    /**
     * Define el valor de la propiedad treeFolder.
     * 
     */
    public void setTreeFolder(boolean value) {
        this.treeFolder = value;
    }

    /**
     * Obtiene el valor de la propiedad sourceFolder.
     * 
     */
    public boolean isSourceFolder() {
        return sourceFolder;
    }

    /**
     * Define el valor de la propiedad sourceFolder.
     * 
     */
    public void setSourceFolder(boolean value) {
        this.sourceFolder = value;
    }

    /**
     * Gets the value of the modelClassesAssociated property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the modelClassesAssociated property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getModelClassesAssociated().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getModelClassesAssociated() {
        if (modelClassesAssociated == null) {
            modelClassesAssociated = new ArrayList<String>();
        }
        return this.modelClassesAssociated;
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

}
