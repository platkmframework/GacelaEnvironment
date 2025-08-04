//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.09 a las 07:16:39 PM COT 
//


package com.gacelaenvironment.repository.solutions.searchlayout;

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
 *         &lt;element ref="{}fieldId"/>
 *         &lt;element name="label" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element ref="{}controlType"/>
 *         &lt;element ref="{}comboDescriptionFieldsLayout" maxOccurs="unbounded"/>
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
    "fieldId",
    "label",
    "controlType",
    "comboDescriptionFieldsLayout"
})
@XmlRootElement(name = "CriteriaFieldLayout")
public class CriteriaFieldLayout {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String fieldId;
    @XmlElement(required = true)
    protected Object label;
    @XmlElement(required = true)
    protected String controlType;
    @XmlElement(required = true)
    protected List<String> comboDescriptionFieldsLayout;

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
     * Obtiene el valor de la propiedad label.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getLabel() {
        return label;
    }

    /**
     * Define el valor de la propiedad label.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setLabel(Object value) {
        this.label = value;
    }

    /**
     * Obtiene el valor de la propiedad controlType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getControlType() {
        return controlType;
    }

    /**
     * Define el valor de la propiedad controlType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setControlType(String value) {
        this.controlType = value;
    }

    /**
     * Gets the value of the comboDescriptionFieldsLayout property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the comboDescriptionFieldsLayout property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComboDescriptionFieldsLayout().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getComboDescriptionFieldsLayout() {
        if (comboDescriptionFieldsLayout == null) {
            comboDescriptionFieldsLayout = new ArrayList<String>();
        }
        return this.comboDescriptionFieldsLayout;
    }

}
