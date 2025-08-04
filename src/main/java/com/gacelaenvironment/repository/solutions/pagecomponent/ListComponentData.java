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
 *         &lt;element ref="{}type"/>
 *         &lt;element ref="{}ComponentDataEnumeration" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComponentSelectData"/>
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
    "type",
    "componentDataEnumeration",
    "componentSelectData"
})
@XmlRootElement(name = "ListComponentData")
public class ListComponentData {

    @XmlElement(required = true)
    protected String type;
    @XmlElement(name = "ComponentDataEnumeration", required = true)
    protected List<String> componentDataEnumeration;
    @XmlElement(name = "ComponentSelectData", required = true)
    protected ComponentSelectData componentSelectData;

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
     * Gets the value of the componentDataEnumeration property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the componentDataEnumeration property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentDataEnumeration().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getComponentDataEnumeration() {
        if (componentDataEnumeration == null) {
            componentDataEnumeration = new ArrayList<String>();
        }
        return this.componentDataEnumeration;
    }

    /**
     * Obtiene el valor de la propiedad componentSelectData.
     * 
     * @return
     *     possible object is
     *     {@link ComponentSelectData }
     *     
     */
    public ComponentSelectData getComponentSelectData() {
        return componentSelectData;
    }

    /**
     * Define el valor de la propiedad componentSelectData.
     * 
     * @param value
     *     allowed object is
     *     {@link ComponentSelectData }
     *     
     */
    public void setComponentSelectData(ComponentSelectData value) {
        this.componentSelectData = value;
    }

}
