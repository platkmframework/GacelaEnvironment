//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.09.04 a las 10:06:37 PM COT 
//


package com.gacelaenvironment.repository.solutions.trace;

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
 *         &lt;element ref="{}name"/>
 *         &lt;element ref="{}readObjectTemplate"/>
 *         &lt;element ref="{}insertObjectTemplate"/>
 *         &lt;element ref="{}removeObjectTemplate"/>
 *         &lt;element ref="{}deleteObjectTemplate"/>
 *         &lt;element ref="{}Attributes" maxOccurs="unbounded"/>
 *         &lt;element name="FieldTrace" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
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
    "name",
    "readObjectTemplate",
    "insertObjectTemplate",
    "removeObjectTemplate",
    "deleteObjectTemplate",
    "attributes",
    "fieldTrace"
})
@XmlRootElement(name = "ObjectAccessTrace")
public class ObjectAccessTrace {

    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String readObjectTemplate;
    @XmlElement(required = true)
    protected String insertObjectTemplate;
    @XmlElement(required = true)
    protected String removeObjectTemplate;
    @XmlElement(required = true)
    protected String deleteObjectTemplate;
    @XmlElement(name = "Attributes", required = true)
    protected List<String> attributes;
    @XmlElement(name = "FieldTrace", required = true)
    protected List<String> fieldTrace;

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
     * Obtiene el valor de la propiedad readObjectTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReadObjectTemplate() {
        return readObjectTemplate;
    }

    /**
     * Define el valor de la propiedad readObjectTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReadObjectTemplate(String value) {
        this.readObjectTemplate = value;
    }

    /**
     * Obtiene el valor de la propiedad insertObjectTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInsertObjectTemplate() {
        return insertObjectTemplate;
    }

    /**
     * Define el valor de la propiedad insertObjectTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInsertObjectTemplate(String value) {
        this.insertObjectTemplate = value;
    }

    /**
     * Obtiene el valor de la propiedad removeObjectTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemoveObjectTemplate() {
        return removeObjectTemplate;
    }

    /**
     * Define el valor de la propiedad removeObjectTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemoveObjectTemplate(String value) {
        this.removeObjectTemplate = value;
    }

    /**
     * Obtiene el valor de la propiedad deleteObjectTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeleteObjectTemplate() {
        return deleteObjectTemplate;
    }

    /**
     * Define el valor de la propiedad deleteObjectTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeleteObjectTemplate(String value) {
        this.deleteObjectTemplate = value;
    }

    /**
     * Gets the value of the attributes property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the attributes property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAttributes().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getAttributes() {
        if (attributes == null) {
            attributes = new ArrayList<String>();
        }
        return this.attributes;
    }

    /**
     * Gets the value of the fieldTrace property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the fieldTrace property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFieldTrace().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getFieldTrace() {
        if (fieldTrace == null) {
            fieldTrace = new ArrayList<String>();
        }
        return this.fieldTrace;
    }

}
