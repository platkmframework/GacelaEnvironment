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
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}parentId"/>
 *         &lt;element ref="{}editable"/>
 *         &lt;element ref="{}mainContainerParentId"/>
 *         &lt;element name="sqlSelected" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="sqlNoSelected" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}resultClassName"/>
 *         &lt;element ref="{}stereotypeIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ListComponentData"/>
 *         &lt;element ref="{}TaggedValueData" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComponentVisualProperty" maxOccurs="unbounded"/>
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
    "comment",
    "parentId",
    "editable",
    "mainContainerParentId",
    "sqlSelected",
    "sqlNoSelected",
    "resultClassName",
    "stereotypeIds",
    "listComponentData",
    "taggedValueData",
    "componentVisualProperty",
    "rectangle"
})
@XmlRootElement(name = "ListSelectionComponent")
public class ListSelectionComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String objectId;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String parentId;
    protected boolean editable;
    @XmlElement(required = true)
    protected String mainContainerParentId;
    @XmlElement(required = true)
    protected String sqlSelected;
    @XmlElement(required = true)
    protected String sqlNoSelected;
    @XmlElement(required = true)
    protected String resultClassName;
    @XmlElement(required = true)
    protected List<String> stereotypeIds;
    @XmlElement(name = "ListComponentData", required = true)
    protected ListComponentData listComponentData;
    @XmlElement(name = "TaggedValueData", required = true)
    protected List<TaggedValueData> taggedValueData;
    @XmlElement(name = "ComponentVisualProperty", required = true)
    protected List<ComponentVisualProperty> componentVisualProperty;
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
     * Obtiene el valor de la propiedad sqlSelected.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSqlSelected() {
        return sqlSelected;
    }

    /**
     * Define el valor de la propiedad sqlSelected.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSqlSelected(String value) {
        this.sqlSelected = value;
    }

    /**
     * Obtiene el valor de la propiedad sqlNoSelected.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSqlNoSelected() {
        return sqlNoSelected;
    }

    /**
     * Define el valor de la propiedad sqlNoSelected.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSqlNoSelected(String value) {
        this.sqlNoSelected = value;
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
     * Obtiene el valor de la propiedad listComponentData.
     * 
     * @return
     *     possible object is
     *     {@link ListComponentData }
     *     
     */
    public ListComponentData getListComponentData() {
        return listComponentData;
    }

    /**
     * Define el valor de la propiedad listComponentData.
     * 
     * @param value
     *     allowed object is
     *     {@link ListComponentData }
     *     
     */
    public void setListComponentData(ListComponentData value) {
        this.listComponentData = value;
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
