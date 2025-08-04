//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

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
 *         &lt;element ref="{}fieldId"/>
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}parentId"/>
 *         &lt;element ref="{}mainContainerParentId"/>
 *         &lt;element ref="{}declarative"/>
 *         &lt;element ref="{}ComponentVisualProperty" maxOccurs="unbounded"/>
 *         &lt;element ref="{}Rectangle"/>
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
    "fieldId",
    "comment",
    "parentId",
    "mainContainerParentId",
    "declarative",
    "componentVisualProperty",
    "rectangle"
})
@XmlRootElement(name = "ComboSearchComponent")
public class ComboSearchComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String fieldId;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String parentId;
    @XmlElement(required = true)
    protected String mainContainerParentId;
    protected boolean declarative;
    @XmlElement(name = "ComponentVisualProperty", required = true)
    protected List<ComponentVisualProperty> componentVisualProperty;
    @XmlElement(name = "Rectangle", required = true)
    protected Rectangle rectangle;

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
     * Obtiene el valor de la propiedad fieldId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldId() {
        return fieldId;
    }

    /**
     * Define el valor de la propiedad fieldId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldId(String value) {
        this.fieldId = value;
    }

    /**
     * Obtiene el valor de la propiedad comment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Define el valor de la propiedad comment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

    /**
     * Obtiene el valor de la propiedad parentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * Define el valor de la propiedad parentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }

    /**
     * Obtiene el valor de la propiedad mainContainerParentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMainContainerParentId() {
        return mainContainerParentId;
    }

    /**
     * Define el valor de la propiedad mainContainerParentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMainContainerParentId(String value) {
        this.mainContainerParentId = value;
    }

    /**
     * Obtiene el valor de la propiedad declarative.
     * 
     */
    public boolean isDeclarative() {
        return declarative;
    }

    /**
     * Define el valor de la propiedad declarative.
     * 
     */
    public void setDeclarative(boolean value) {
        this.declarative = value;
    }

    /**
     * Gets the value of the componentVisualProperty property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the componentVisualProperty property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentVisualProperty().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComponentVisualProperty }
     * 
     * 
     */
    public List<ComponentVisualProperty> getComponentVisualProperty() {
        if (componentVisualProperty == null) {
            componentVisualProperty = new ArrayList<ComponentVisualProperty>();
        }
        return this.componentVisualProperty;
    }

    /**
     * Obtiene el valor de la propiedad rectangle.
     * 
     * @return
     *     possible object is
     *     {@link Rectangle }
     *     
     */
    public Rectangle getRectangle() {
        return rectangle;
    }

    /**
     * Define el valor de la propiedad rectangle.
     * 
     * @param value
     *     allowed object is
     *     {@link Rectangle }
     *     
     */
    public void setRectangle(Rectangle value) {
        this.rectangle = value;
    }

}
