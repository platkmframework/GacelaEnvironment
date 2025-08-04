//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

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
 *         &lt;element ref="{}objectId"/>
 *         &lt;element ref="{}fieldFkId"/>
 *         &lt;element ref="{}parentId"/>
 *         &lt;element ref="{}mainContainerParentId"/>
 *         &lt;element ref="{}resultClassName"/>
 *         &lt;element ref="{}namedQueryId"/>
 *         &lt;element ref="{}declarative"/>
 *         &lt;element ref="{}editable"/>
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}columCount"/>
 *         &lt;element ref="{}stereotypeIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComponentVisualProperty" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TaggedValueData" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ColumnHeadComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}CellComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}Rectangle"/>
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
    "objectId",
    "fieldFkId",
    "parentId",
    "mainContainerParentId",
    "resultClassName",
    "namedQueryId",
    "declarative",
    "editable",
    "comment",
    "columCount",
    "stereotypeIds",
    "componentVisualProperty",
    "taggedValueData",
    "columnHeadComponent",
    "cellComponent",
    "rectangle"
})
@XmlRootElement(name = "TableComponent")
public class TableComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String objectId;
    @XmlElement(required = true)
    protected String fieldFkId;
    @XmlElement(required = true)
    protected String parentId;
    @XmlElement(required = true)
    protected String mainContainerParentId;
    @XmlElement(required = true)
    protected String resultClassName;
    @XmlElement(required = true)
    protected String namedQueryId;
    protected boolean declarative;
    protected boolean editable;
    @XmlElement(required = true)
    protected String comment;
    protected int columCount;
    @XmlElement(required = true)
    protected List<String> stereotypeIds;
    @XmlElement(name = "ComponentVisualProperty", required = true)
    protected List<ComponentVisualProperty> componentVisualProperty;
    @XmlElement(name = "TaggedValueData", required = true)
    protected List<TaggedValueData> taggedValueData;
    @XmlElement(name = "ColumnHeadComponent", required = true)
    protected List<ColumnHeadComponent> columnHeadComponent;
    @XmlElement(name = "CellComponent", required = true)
    protected List<CellComponent> cellComponent;
    @XmlElement(name = "Rectangle", required = true)
    protected Rectangle rectangle;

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
     * Obtiene el valor de la propiedad objectId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectId() {
        return objectId;
    }

    /**
     * Define el valor de la propiedad objectId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectId(String value) {
        this.objectId = value;
    }

    /**
     * Obtiene el valor de la propiedad fieldFkId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldFkId() {
        return fieldFkId;
    }

    /**
     * Define el valor de la propiedad fieldFkId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldFkId(String value) {
        this.fieldFkId = value;
    }

    /**
     * Obtiene el valor de la propiedad parentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * Define el valor de la propiedad parentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }

    /**
     * Obtiene el valor de la propiedad mainContainerParentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMainContainerParentId() {
        return mainContainerParentId;
    }

    /**
     * Define el valor de la propiedad mainContainerParentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMainContainerParentId(String value) {
        this.mainContainerParentId = value;
    }

    /**
     * Obtiene el valor de la propiedad resultClassName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResultClassName() {
        return resultClassName;
    }

    /**
     * Define el valor de la propiedad resultClassName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResultClassName(String value) {
        this.resultClassName = value;
    }

    /**
     * Obtiene el valor de la propiedad namedQueryId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNamedQueryId() {
        return namedQueryId;
    }

    /**
     * Define el valor de la propiedad namedQueryId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNamedQueryId(String value) {
        this.namedQueryId = value;
    }

    /**
     * Obtiene el valor de la propiedad declarative.
     * 
     */
    public boolean isDeclarative() {
        return declarative;
    }

    /**
     * Define el valor de la propiedad declarative.
     * 
     */
    public void setDeclarative(boolean value) {
        this.declarative = value;
    }

    /**
     * Obtiene el valor de la propiedad editable.
     * 
     */
    public boolean isEditable() {
        return editable;
    }

    /**
     * Define el valor de la propiedad editable.
     * 
     */
    public void setEditable(boolean value) {
        this.editable = value;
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
     * Obtiene el valor de la propiedad columCount.
     * 
     */
    public int getColumCount() {
        return columCount;
    }

    /**
     * Define el valor de la propiedad columCount.
     * 
     */
    public void setColumCount(int value) {
        this.columCount = value;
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
     * Gets the value of the componentVisualProperty property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the componentVisualProperty property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentVisualProperty().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComponentVisualProperty }
     * 
     * 
     */
    public List<ComponentVisualProperty> getComponentVisualProperty() {
        if (componentVisualProperty == null) {
            componentVisualProperty = new ArrayList<ComponentVisualProperty>();
        }
        return this.componentVisualProperty;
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
     * Gets the value of the columnHeadComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the columnHeadComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getColumnHeadComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ColumnHeadComponent }
     * 
     * 
     */
    public List<ColumnHeadComponent> getColumnHeadComponent() {
        if (columnHeadComponent == null) {
            columnHeadComponent = new ArrayList<ColumnHeadComponent>();
        }
        return this.columnHeadComponent;
    }

    /**
     * Gets the value of the cellComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cellComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCellComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CellComponent }
     * 
     * 
     */
    public List<CellComponent> getCellComponent() {
        if (cellComponent == null) {
            cellComponent = new ArrayList<CellComponent>();
        }
        return this.cellComponent;
    }

    /**
     * Obtiene el valor de la propiedad rectangle.
     * 
     * @return
     *     possible object is
     *     {@link Rectangle }
     *     
     */
    public Rectangle getRectangle() {
        return rectangle;
    }

    /**
     * Define el valor de la propiedad rectangle.
     * 
     * @param value
     *     allowed object is
     *     {@link Rectangle }
     *     
     */
    public void setRectangle(Rectangle value) {
        this.rectangle = value;
    }

}
