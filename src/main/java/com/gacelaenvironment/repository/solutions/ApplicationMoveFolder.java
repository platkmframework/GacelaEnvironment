//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.01.03 a las 06:22:54 PM COT 
//


package com.gacelaenvironment.repository.solutions;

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
 *         &lt;element ref="{}fromSolutionFolder"/>
 *         &lt;element ref="{}toSolutionUserProjectFolder"/>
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
    "fromSolutionFolder",
    "toSolutionUserProjectFolder"
})
@XmlRootElement(name = "applicationMoveFolder")
public class ApplicationMoveFolder {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String fromSolutionFolder;
    @XmlElement(required = true)
    protected String toSolutionUserProjectFolder;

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
     * Obtiene el valor de la propiedad fromSolutionFolder.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFromSolutionFolder() {
        return fromSolutionFolder;
    }

    /**
     * Define el valor de la propiedad fromSolutionFolder.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFromSolutionFolder(String value) {
        this.fromSolutionFolder = value;
    }

    /**
     * Obtiene el valor de la propiedad toSolutionUserProjectFolder.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getToSolutionUserProjectFolder() {
        return toSolutionUserProjectFolder;
    }

    /**
     * Define el valor de la propiedad toSolutionUserProjectFolder.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setToSolutionUserProjectFolder(String value) {
        this.toSolutionUserProjectFolder = value;
    }

}
