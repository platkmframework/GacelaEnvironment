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
 *         &lt;element ref="{}AuthenticationTrace"/>
 *         &lt;element ref="{}AuthorizationTrace"/>
 *         &lt;element ref="{}ClassAccessTrace"/>
 *         &lt;element ref="{}ObjectAccessTrace" maxOccurs="unbounded"/>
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
    "authenticationTrace",
    "authorizationTrace",
    "classAccessTrace",
    "objectAccessTrace"
})
@XmlRootElement(name = "TraceConfigurations")
public class TraceConfigurations {

    @XmlElement(name = "AuthenticationTrace", required = true)
    protected AuthenticationTrace authenticationTrace;
    @XmlElement(name = "AuthorizationTrace", required = true)
    protected AuthorizationTrace authorizationTrace;
    @XmlElement(name = "ClassAccessTrace", required = true)
    protected ClassAccessTrace classAccessTrace;
    @XmlElement(name = "ObjectAccessTrace", required = true)
    protected List<ObjectAccessTrace> objectAccessTrace;

    /**
     * Obtiene el valor de la propiedad authenticationTrace.
     * 
     * @return
     *     possible object is
     *     {@link AuthenticationTrace }
     *     
     */
    public AuthenticationTrace getAuthenticationTrace() {
        return authenticationTrace;
    }

    /**
     * Define el valor de la propiedad authenticationTrace.
     * 
     * @param value
     *     allowed object is
     *     {@link AuthenticationTrace }
     *     
     */
    public void setAuthenticationTrace(AuthenticationTrace value) {
        this.authenticationTrace = value;
    }

    /**
     * Obtiene el valor de la propiedad authorizationTrace.
     * 
     * @return
     *     possible object is
     *     {@link AuthorizationTrace }
     *     
     */
    public AuthorizationTrace getAuthorizationTrace() {
        return authorizationTrace;
    }

    /**
     * Define el valor de la propiedad authorizationTrace.
     * 
     * @param value
     *     allowed object is
     *     {@link AuthorizationTrace }
     *     
     */
    public void setAuthorizationTrace(AuthorizationTrace value) {
        this.authorizationTrace = value;
    }

    /**
     * Obtiene el valor de la propiedad classAccessTrace.
     * 
     * @return
     *     possible object is
     *     {@link ClassAccessTrace }
     *     
     */
    public ClassAccessTrace getClassAccessTrace() {
        return classAccessTrace;
    }

    /**
     * Define el valor de la propiedad classAccessTrace.
     * 
     * @param value
     *     allowed object is
     *     {@link ClassAccessTrace }
     *     
     */
    public void setClassAccessTrace(ClassAccessTrace value) {
        this.classAccessTrace = value;
    }

    /**
     * Gets the value of the objectAccessTrace property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the objectAccessTrace property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getObjectAccessTrace().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ObjectAccessTrace }
     * 
     * 
     */
    public List<ObjectAccessTrace> getObjectAccessTrace() {
        if (objectAccessTrace == null) {
            objectAccessTrace = new ArrayList<ObjectAccessTrace>();
        }
        return this.objectAccessTrace;
    }

}
