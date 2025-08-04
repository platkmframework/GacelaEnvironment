//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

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
 *         &lt;element ref="{}label"/>
 *         &lt;element ref="{}attributeName"/>
 *         &lt;element ref="{}NodeComponent"/>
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
    "label",
    "attributeName",
    "nodeComponent",
    "rectangle"
})
@XmlRootElement(name = "ObjectColumnComponent")
public class ObjectColumnComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String label;
    @XmlElement(required = true)
    protected String attributeName;
    @XmlElement(name = "NodeComponent", required = true)
    protected NodeComponent nodeComponent;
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
     * Obtiene el valor de la propiedad label.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLabel() {
        return label;
    }

    /**
     * Define el valor de la propiedad label.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLabel(String value) {
        this.label = value;
    }

    /**
     * Obtiene el valor de la propiedad attributeName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAttributeName() {
        return attributeName;
    }

    /**
     * Define el valor de la propiedad attributeName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAttributeName(String value) {
        this.attributeName = value;
    }

    /**
     * Obtiene el valor de la propiedad nodeComponent.
     * 
     * @return
     *     possible object is
     *     {@link NodeComponent }
     *     
     */
    public NodeComponent getNodeComponent() {
        return nodeComponent;
    }

    /**
     * Define el valor de la propiedad nodeComponent.
     * 
     * @param value
     *     allowed object is
     *     {@link NodeComponent }
     *     
     */
    public void setNodeComponent(NodeComponent value) {
        this.nodeComponent = value;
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
