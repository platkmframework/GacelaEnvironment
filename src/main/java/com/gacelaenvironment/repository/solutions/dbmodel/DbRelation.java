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
 *         &lt;element ref="{}modelId"/>
 *         &lt;element name="parentTableId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="childTableId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="parentPkFieldIds" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
 *         &lt;element name="childPkFiledIds" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
 *         &lt;element ref="{}childManyToManyPkFieldNames" maxOccurs="unbounded"/>
 *         &lt;element ref="{}parentManyToManyPkFieldNames" maxOccurs="unbounded"/>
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
    "modelId",
    "parentTableId",
    "childTableId",
    "parentPkFieldIds",
    "childPkFiledIds",
    "childManyToManyPkFieldNames",
    "parentManyToManyPkFieldNames",
    "stereotypeIds",
    "taggedValueData"
})
@XmlRootElement(name = "DbRelation")
public class DbRelation {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String type;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String modelId;
    @XmlElement(required = true)
    protected String parentTableId;
    @XmlElement(required = true)
    protected String childTableId;
    @XmlElement(required = true)
    protected List<String> parentPkFieldIds;
    @XmlElement(required = true)
    protected List<String> childPkFiledIds;
    @XmlElement(required = true)
    protected List<String> childManyToManyPkFieldNames;
    @XmlElement(required = true)
    protected List<String> parentManyToManyPkFieldNames;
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
     * Obtiene el valor de la propiedad parentTableId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentTableId() {
        return parentTableId;
    }

    /**
     * Define el valor de la propiedad parentTableId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentTableId(String value) {
        this.parentTableId = value;
    }

    /**
     * Obtiene el valor de la propiedad childTableId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChildTableId() {
        return childTableId;
    }

    /**
     * Define el valor de la propiedad childTableId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChildTableId(String value) {
        this.childTableId = value;
    }

    /**
     * Gets the value of the parentPkFieldIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the parentPkFieldIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParentPkFieldIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getParentPkFieldIds() {
        if (parentPkFieldIds == null) {
            parentPkFieldIds = new ArrayList<String>();
        }
        return this.parentPkFieldIds;
    }

    /**
     * Gets the value of the childPkFiledIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the childPkFiledIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChildPkFiledIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getChildPkFiledIds() {
        if (childPkFiledIds == null) {
            childPkFiledIds = new ArrayList<String>();
        }
        return this.childPkFiledIds;
    }

    /**
     * Gets the value of the childManyToManyPkFieldNames property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the childManyToManyPkFieldNames property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChildManyToManyPkFieldNames().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getChildManyToManyPkFieldNames() {
        if (childManyToManyPkFieldNames == null) {
            childManyToManyPkFieldNames = new ArrayList<String>();
        }
        return this.childManyToManyPkFieldNames;
    }

    /**
     * Gets the value of the parentManyToManyPkFieldNames property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the parentManyToManyPkFieldNames property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParentManyToManyPkFieldNames().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getParentManyToManyPkFieldNames() {
        if (parentManyToManyPkFieldNames == null) {
            parentManyToManyPkFieldNames = new ArrayList<String>();
        }
        return this.parentManyToManyPkFieldNames;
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
