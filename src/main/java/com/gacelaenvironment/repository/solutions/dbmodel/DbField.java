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
 *         &lt;element ref="{}type"/>
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}defaultValue"/>
 *         &lt;element ref="{}modelId"/>
 *         &lt;element name="pk" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="nullable" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="autoIncrement" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="autoIncrementType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fk" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="unique" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="fkTableId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="defaultField" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="precision" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="scale" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="modelClassDiscriminatorId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="includedByPkRelation" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
 *         &lt;element name="includedByFkNotNullRelation" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
 *         &lt;element name="includedByFkNullRelation" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
 *         &lt;element name="createdByRelation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element ref="{}stereotypeIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TaggedValueData" maxOccurs="unbounded"/>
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
    "comment",
    "defaultValue",
    "modelId",
    "pk",
    "nullable",
    "autoIncrement",
    "autoIncrementType",
    "fk",
    "unique",
    "fkTableId",
    "defaultField",
    "precision",
    "scale",
    "modelClassDiscriminatorId",
    "includedByPkRelation",
    "includedByFkNotNullRelation",
    "includedByFkNullRelation",
    "createdByRelation",
    "stereotypeIds",
    "taggedValueData"
})
@XmlRootElement(name = "DbField")
public class DbField {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String type;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String defaultValue;
    @XmlElement(required = true)
    protected String modelId;
    protected boolean pk;
    protected boolean nullable;
    protected boolean autoIncrement;
    @XmlElement(required = true)
    protected String autoIncrementType;
    protected boolean fk;
    protected boolean unique;
    @XmlElement(required = true)
    protected String fkTableId;
    protected boolean defaultField;
    @XmlElement(required = true)
    protected String precision;
    @XmlElement(required = true)
    protected String scale;
    @XmlElement(required = true)
    protected String modelClassDiscriminatorId;
    @XmlElement(required = true)
    protected List<String> includedByPkRelation;
    @XmlElement(required = true)
    protected List<String> includedByFkNotNullRelation;
    @XmlElement(required = true)
    protected List<String> includedByFkNullRelation;
    protected boolean createdByRelation;
    @XmlElement(required = true)
    protected List<String> stereotypeIds;
    @XmlElement(name = "TaggedValueData", required = true)
    protected List<TaggedValueData> taggedValueData;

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
     * Obtiene el valor de la propiedad defaultValue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefaultValue() {
        return defaultValue;
    }

    /**
     * Define el valor de la propiedad defaultValue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefaultValue(String value) {
        this.defaultValue = value;
    }

    /**
     * Obtiene el valor de la propiedad modelId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModelId() {
        return modelId;
    }

    /**
     * Define el valor de la propiedad modelId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModelId(String value) {
        this.modelId = value;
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
     * Obtiene el valor de la propiedad fkTableId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFkTableId() {
        return fkTableId;
    }

    /**
     * Define el valor de la propiedad fkTableId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFkTableId(String value) {
        this.fkTableId = value;
    }

    /**
     * Obtiene el valor de la propiedad defaultField.
     * 
     */
    public boolean isDefaultField() {
        return defaultField;
    }

    /**
     * Define el valor de la propiedad defaultField.
     * 
     */
    public void setDefaultField(boolean value) {
        this.defaultField = value;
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

    /**
     * Obtiene el valor de la propiedad modelClassDiscriminatorId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModelClassDiscriminatorId() {
        return modelClassDiscriminatorId;
    }

    /**
     * Define el valor de la propiedad modelClassDiscriminatorId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModelClassDiscriminatorId(String value) {
        this.modelClassDiscriminatorId = value;
    }

    /**
     * Gets the value of the includedByPkRelation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the includedByPkRelation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIncludedByPkRelation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getIncludedByPkRelation() {
        if (includedByPkRelation == null) {
            includedByPkRelation = new ArrayList<String>();
        }
        return this.includedByPkRelation;
    }

    /**
     * Gets the value of the includedByFkNotNullRelation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the includedByFkNotNullRelation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIncludedByFkNotNullRelation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getIncludedByFkNotNullRelation() {
        if (includedByFkNotNullRelation == null) {
            includedByFkNotNullRelation = new ArrayList<String>();
        }
        return this.includedByFkNotNullRelation;
    }

    /**
     * Gets the value of the includedByFkNullRelation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the includedByFkNullRelation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIncludedByFkNullRelation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getIncludedByFkNullRelation() {
        if (includedByFkNullRelation == null) {
            includedByFkNullRelation = new ArrayList<String>();
        }
        return this.includedByFkNullRelation;
    }

    /**
     * Obtiene el valor de la propiedad createdByRelation.
     * 
     */
    public boolean isCreatedByRelation() {
        return createdByRelation;
    }

    /**
     * Define el valor de la propiedad createdByRelation.
     * 
     */
    public void setCreatedByRelation(boolean value) {
        this.createdByRelation = value;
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

}
