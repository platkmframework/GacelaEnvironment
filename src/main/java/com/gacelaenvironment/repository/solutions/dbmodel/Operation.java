//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.09 a las 07:16:15 PM COT 
//


package com.gacelaenvironment.repository.solutions.dbmodel;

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
 *         &lt;element ref="{}name"/>
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}visibility"/>
 *         &lt;element ref="{}abstract"/>
 *         &lt;element ref="{}concurrency"/>
 *         &lt;element ref="{}ownerScope"/>
 *         &lt;element ref="{}query"/>
 *         &lt;element ref="{}typeModifier"/>
 *         &lt;element ref="{}returnType"/>
 *         &lt;element name="typeManual" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element ref="{}returnTypeReferenced"/>
 *         &lt;element ref="{}TaggedValueData" maxOccurs="unbounded"/>
 *         &lt;element ref="{}stereotypeIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}parameters" maxOccurs="unbounded"/>
 *         &lt;element ref="{}Restrictions" maxOccurs="unbounded"/>
 *         &lt;element ref="{}Reference" maxOccurs="unbounded"/>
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
    "comment",
    "visibility",
    "_abstract",
    "concurrency",
    "ownerScope",
    "query",
    "typeModifier",
    "returnType",
    "typeManual",
    "returnTypeReferenced",
    "taggedValueData",
    "stereotypeIds",
    "parameters",
    "restrictions",
    "reference"
})
@XmlRootElement(name = "Operation")
public class Operation {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String visibility;
    @XmlElement(name = "abstract")
    protected boolean _abstract;
    @XmlElement(required = true)
    protected String concurrency;
    @XmlElement(required = true)
    protected String ownerScope;
    protected boolean query;
    @XmlElement(required = true)
    protected String typeModifier;
    @XmlElement(required = true)
    protected String returnType;
    protected boolean typeManual;
    protected boolean returnTypeReferenced;
    @XmlElement(name = "TaggedValueData", required = true)
    protected List<TaggedValueData> taggedValueData;
    @XmlElement(required = true)
    protected List<String> stereotypeIds;
    @XmlElement(required = true)
    protected List<Parameters> parameters;
    @XmlElement(name = "Restrictions", required = true)
    protected List<Restrictions> restrictions;
    @XmlElement(name = "Reference", required = true)
    protected List<Reference> reference;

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
     * Obtiene el valor de la propiedad comment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Define el valor de la propiedad comment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

    /**
     * Obtiene el valor de la propiedad visibility.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVisibility() {
        return visibility;
    }

    /**
     * Define el valor de la propiedad visibility.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVisibility(String value) {
        this.visibility = value;
    }

    /**
     * Obtiene el valor de la propiedad abstract.
     * 
     */
    public boolean isAbstract() {
        return _abstract;
    }

    /**
     * Define el valor de la propiedad abstract.
     * 
     */
    public void setAbstract(boolean value) {
        this._abstract = value;
    }

    /**
     * Obtiene el valor de la propiedad concurrency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConcurrency() {
        return concurrency;
    }

    /**
     * Define el valor de la propiedad concurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConcurrency(String value) {
        this.concurrency = value;
    }

    /**
     * Obtiene el valor de la propiedad ownerScope.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwnerScope() {
        return ownerScope;
    }

    /**
     * Define el valor de la propiedad ownerScope.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwnerScope(String value) {
        this.ownerScope = value;
    }

    /**
     * Obtiene el valor de la propiedad query.
     * 
     */
    public boolean isQuery() {
        return query;
    }

    /**
     * Define el valor de la propiedad query.
     * 
     */
    public void setQuery(boolean value) {
        this.query = value;
    }

    /**
     * Obtiene el valor de la propiedad typeModifier.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTypeModifier() {
        return typeModifier;
    }

    /**
     * Define el valor de la propiedad typeModifier.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTypeModifier(String value) {
        this.typeModifier = value;
    }

    /**
     * Obtiene el valor de la propiedad returnType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReturnType() {
        return returnType;
    }

    /**
     * Define el valor de la propiedad returnType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReturnType(String value) {
        this.returnType = value;
    }

    /**
     * Obtiene el valor de la propiedad typeManual.
     * 
     */
    public boolean isTypeManual() {
        return typeManual;
    }

    /**
     * Define el valor de la propiedad typeManual.
     * 
     */
    public void setTypeManual(boolean value) {
        this.typeManual = value;
    }

    /**
     * Obtiene el valor de la propiedad returnTypeReferenced.
     * 
     */
    public boolean isReturnTypeReferenced() {
        return returnTypeReferenced;
    }

    /**
     * Define el valor de la propiedad returnTypeReferenced.
     * 
     */
    public void setReturnTypeReferenced(boolean value) {
        this.returnTypeReferenced = value;
    }

    /**
     * Gets the value of the taggedValueData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the taggedValueData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTaggedValueData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TaggedValueData }
     * 
     * 
     */
    public List<TaggedValueData> getTaggedValueData() {
        if (taggedValueData == null) {
            taggedValueData = new ArrayList<TaggedValueData>();
        }
        return this.taggedValueData;
    }

    /**
     * Gets the value of the stereotypeIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the stereotypeIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStereotypeIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getStereotypeIds() {
        if (stereotypeIds == null) {
            stereotypeIds = new ArrayList<String>();
        }
        return this.stereotypeIds;
    }

    /**
     * Gets the value of the parameters property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the parameters property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParameters().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Parameters }
     * 
     * 
     */
    public List<Parameters> getParameters() {
        if (parameters == null) {
            parameters = new ArrayList<Parameters>();
        }
        return this.parameters;
    }

    /**
     * Gets the value of the restrictions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the restrictions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRestrictions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Restrictions }
     * 
     * 
     */
    public List<Restrictions> getRestrictions() {
        if (restrictions == null) {
            restrictions = new ArrayList<Restrictions>();
        }
        return this.restrictions;
    }

    /**
     * Gets the value of the reference property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the reference property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getReference().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Reference }
     * 
     * 
     */
    public List<Reference> getReference() {
        if (reference == null) {
            reference = new ArrayList<Reference>();
        }
        return this.reference;
    }

}
