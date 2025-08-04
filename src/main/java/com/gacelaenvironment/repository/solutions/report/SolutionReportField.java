//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.09.05 a las 09:29:43 PM COT 
//


package com.gacelaenvironment.repository.solutions.report;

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
 *         &lt;element name="solutionTableId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="solutionFieldId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="group" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="ordered" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="index" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="summarize" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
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
    "solutionTableId",
    "solutionFieldId",
    "group",
    "ordered",
    "type",
    "index",
    "summarize"
})
@XmlRootElement(name = "SolutionReportField")
public class SolutionReportField {

    @XmlElement(required = true)
    protected Object solutionTableId;
    @XmlElement(required = true)
    protected Object solutionFieldId;
    @XmlElement(required = true)
    protected Object group;
    @XmlElement(required = true)
    protected Object ordered;
    @XmlElement(required = true)
    protected Object type;
    @XmlElement(required = true)
    protected Object index;
    @XmlElement(required = true)
    protected Object summarize;

    /**
     * Obtiene el valor de la propiedad solutionTableId.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getSolutionTableId() {
        return solutionTableId;
    }

    /**
     * Define el valor de la propiedad solutionTableId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setSolutionTableId(Object value) {
        this.solutionTableId = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionFieldId.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getSolutionFieldId() {
        return solutionFieldId;
    }

    /**
     * Define el valor de la propiedad solutionFieldId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setSolutionFieldId(Object value) {
        this.solutionFieldId = value;
    }

    /**
     * Obtiene el valor de la propiedad group.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getGroup() {
        return group;
    }

    /**
     * Define el valor de la propiedad group.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setGroup(Object value) {
        this.group = value;
    }

    /**
     * Obtiene el valor de la propiedad ordered.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getOrdered() {
        return ordered;
    }

    /**
     * Define el valor de la propiedad ordered.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setOrdered(Object value) {
        this.ordered = value;
    }

    /**
     * Obtiene el valor de la propiedad type.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getType() {
        return type;
    }

    /**
     * Define el valor de la propiedad type.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setType(Object value) {
        this.type = value;
    }

    /**
     * Obtiene el valor de la propiedad index.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getIndex() {
        return index;
    }

    /**
     * Define el valor de la propiedad index.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setIndex(Object value) {
        this.index = value;
    }

    /**
     * Obtiene el valor de la propiedad summarize.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getSummarize() {
        return summarize;
    }

    /**
     * Define el valor de la propiedad summarize.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setSummarize(Object value) {
        this.summarize = value;
    }

}
