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
 *         &lt;element ref="{}selectId"/>
 *         &lt;element ref="{}selectDescription" maxOccurs="unbounded"/>
 *         &lt;element ref="{}dataObjectName"/>
 *         &lt;element ref="{}namedQuery"/>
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
    "selectId",
    "selectDescription",
    "dataObjectName",
    "namedQuery"
})
@XmlRootElement(name = "ComponentSelectData")
public class ComponentSelectData {

    @XmlElement(required = true)
    protected String selectId;
    @XmlElement(required = true)
    protected List<String> selectDescription;
    @XmlElement(required = true)
    protected String dataObjectName;
    protected boolean namedQuery;

    /**
     * Obtiene el valor de la propiedad selectId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSelectId() {
        return selectId;
    }

    /**
     * Define el valor de la propiedad selectId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSelectId(String value) {
        this.selectId = value;
    }

    /**
     * Gets the value of the selectDescription property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the selectDescription property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSelectDescription().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getSelectDescription() {
        if (selectDescription == null) {
            selectDescription = new ArrayList<String>();
        }
        return this.selectDescription;
    }

    /**
     * Obtiene el valor de la propiedad dataObjectName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataObjectName() {
        return dataObjectName;
    }

    /**
     * Define el valor de la propiedad dataObjectName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataObjectName(String value) {
        this.dataObjectName = value;
    }

    /**
     * Obtiene el valor de la propiedad namedQuery.
     * 
     */
    public boolean isNamedQuery() {
        return namedQuery;
    }

    /**
     * Define el valor de la propiedad namedQuery.
     * 
     */
    public void setNamedQuery(boolean value) {
        this.namedQuery = value;
    }

}
