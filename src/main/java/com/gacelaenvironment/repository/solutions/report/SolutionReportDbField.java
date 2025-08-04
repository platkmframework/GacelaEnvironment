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
 *         &lt;element name="id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="pk" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="nullable" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="autoIncrement" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="autoIncrementType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fk" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="unique" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="precision" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="scale" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    "name",
    "type",
    "pk",
    "nullable",
    "autoIncrement",
    "autoIncrementType",
    "fk",
    "unique",
    "precision",
    "scale"
})
@XmlRootElement(name = "SolutionReportDbField")
public class SolutionReportDbField {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String type;
    protected boolean pk;
    protected boolean nullable;
    protected boolean autoIncrement;
    @XmlElement(required = true)
    protected String autoIncrementType;
    protected boolean fk;
    protected boolean unique;
    @XmlElement(required = true)
    protected String precision;
    @XmlElement(required = true)
    protected String scale;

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
     * Obtiene el valor de la propiedad pk.
     * 
     */
    public boolean isPk() {
        return pk;
    }

    /**
     * Define el valor de la propiedad pk.
     * 
     */
    public void setPk(boolean value) {
        this.pk = value;
    }

    /**
     * Obtiene el valor de la propiedad nullable.
     * 
     */
    public boolean isNullable() {
        return nullable;
    }

    /**
     * Define el valor de la propiedad nullable.
     * 
     */
    public void setNullable(boolean value) {
        this.nullable = value;
    }

    /**
     * Obtiene el valor de la propiedad autoIncrement.
     * 
     */
    public boolean isAutoIncrement() {
        return autoIncrement;
    }

    /**
     * Define el valor de la propiedad autoIncrement.
     * 
     */
    public void setAutoIncrement(boolean value) {
        this.autoIncrement = value;
    }

    /**
     * Obtiene el valor de la propiedad autoIncrementType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAutoIncrementType() {
        return autoIncrementType;
    }

    /**
     * Define el valor de la propiedad autoIncrementType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAutoIncrementType(String value) {
        this.autoIncrementType = value;
    }

    /**
     * Obtiene el valor de la propiedad fk.
     * 
     */
    public boolean isFk() {
        return fk;
    }

    /**
     * Define el valor de la propiedad fk.
     * 
     */
    public void setFk(boolean value) {
        this.fk = value;
    }

    /**
     * Obtiene el valor de la propiedad unique.
     * 
     */
    public boolean isUnique() {
        return unique;
    }

    /**
     * Define el valor de la propiedad unique.
     * 
     */
    public void setUnique(boolean value) {
        this.unique = value;
    }

    /**
     * Obtiene el valor de la propiedad precision.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrecision() {
        return precision;
    }

    /**
     * Define el valor de la propiedad precision.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrecision(String value) {
        this.precision = value;
    }

    /**
     * Obtiene el valor de la propiedad scale.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getScale() {
        return scale;
    }

    /**
     * Define el valor de la propiedad scale.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setScale(String value) {
        this.scale = value;
    }

}
