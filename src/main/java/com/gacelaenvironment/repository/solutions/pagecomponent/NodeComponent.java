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
 *         &lt;element ref="{}ComponentSimpleClassName"/>
 *         &lt;element ref="{}NodeComponent" maxOccurs="unbounded"/>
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
    "componentSimpleClassName",
    "nodeComponent"
})
@XmlRootElement(name = "NodeComponent")
public class NodeComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(name = "ComponentSimpleClassName", required = true)
    protected String componentSimpleClassName;
    @XmlElement(name = "NodeComponent", required = true)
    protected List<NodeComponent> nodeComponent;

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
     * Obtiene el valor de la propiedad componentSimpleClassName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComponentSimpleClassName() {
        return componentSimpleClassName;
    }

    /**
     * Define el valor de la propiedad componentSimpleClassName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComponentSimpleClassName(String value) {
        this.componentSimpleClassName = value;
    }

    /**
     * Gets the value of the nodeComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the nodeComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getNodeComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NodeComponent }
     * 
     * 
     */
    public List<NodeComponent> getNodeComponent() {
        if (nodeComponent == null) {
            nodeComponent = new ArrayList<NodeComponent>();
        }
        return this.nodeComponent;
    }

}
