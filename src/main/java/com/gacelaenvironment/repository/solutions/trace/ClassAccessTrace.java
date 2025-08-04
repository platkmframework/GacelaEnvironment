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
 *         &lt;element ref="{}ClassTrace" maxOccurs="unbounded"/>
 *         &lt;element ref="{}classTreeAccessTemplate"/>
 *         &lt;element ref="{}Attributes" maxOccurs="unbounded"/>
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
    "classTrace",
    "classTreeAccessTemplate",
    "attributes"
})
@XmlRootElement(name = "ClassAccessTrace")
public class ClassAccessTrace {

    @XmlElement(name = "ClassTrace", required = true)
    protected List<ClassTrace> classTrace;
    @XmlElement(required = true)
    protected String classTreeAccessTemplate;
    @XmlElement(name = "Attributes", required = true)
    protected List<String> attributes;

    /**
     * Gets the value of the classTrace property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the classTrace property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClassTrace().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClassTrace }
     * 
     * 
     */
    public List<ClassTrace> getClassTrace() {
        if (classTrace == null) {
            classTrace = new ArrayList<ClassTrace>();
        }
        return this.classTrace;
    }

    /**
     * Obtiene el valor de la propiedad classTreeAccessTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClassTreeAccessTemplate() {
        return classTreeAccessTemplate;
    }

    /**
     * Define el valor de la propiedad classTreeAccessTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClassTreeAccessTemplate(String value) {
        this.classTreeAccessTemplate = value;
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

}
