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
 *         &lt;element ref="{}loginTemplate"/>
 *         &lt;element ref="{}logoutTemplate"/>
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
    "loginTemplate",
    "logoutTemplate",
    "attributes"
})
@XmlRootElement(name = "AuthenticationTrace")
public class AuthenticationTrace {

    @XmlElement(required = true)
    protected String loginTemplate;
    @XmlElement(required = true)
    protected String logoutTemplate;
    @XmlElement(name = "Attributes", required = true)
    protected List<String> attributes;

    /**
     * Obtiene el valor de la propiedad loginTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLoginTemplate() {
        return loginTemplate;
    }

    /**
     * Define el valor de la propiedad loginTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLoginTemplate(String value) {
        this.loginTemplate = value;
    }

    /**
     * Obtiene el valor de la propiedad logoutTemplate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogoutTemplate() {
        return logoutTemplate;
    }

    /**
     * Define el valor de la propiedad logoutTemplate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogoutTemplate(String value) {
        this.logoutTemplate = value;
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
