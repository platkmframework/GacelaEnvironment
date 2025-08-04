//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.09 a las 07:16:39 PM COT 
//


package com.gacelaenvironment.repository.solutions.searchlayout;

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
 *         &lt;element ref="{}objectId"/>
 *         &lt;element ref="{}title"/>
 *         &lt;element ref="{}CriteriaFieldLayout" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ResultFieldLayout" maxOccurs="unbounded"/>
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
    "objectId",
    "title",
    "criteriaFieldLayout",
    "resultFieldLayout"
})
@XmlRootElement(name = "SearchLayout")
public class SearchLayout {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String objectId;
    @XmlElement(required = true)
    protected String title;
    @XmlElement(name = "CriteriaFieldLayout", required = true)
    protected List<CriteriaFieldLayout> criteriaFieldLayout;
    @XmlElement(name = "ResultFieldLayout", required = true)
    protected List<ResultFieldLayout> resultFieldLayout;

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
     * Obtiene el valor de la propiedad title.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTitle() {
        return title;
    }

    /**
     * Define el valor de la propiedad title.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTitle(String value) {
        this.title = value;
    }

    /**
     * Gets the value of the criteriaFieldLayout property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the criteriaFieldLayout property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCriteriaFieldLayout().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CriteriaFieldLayout }
     * 
     * 
     */
    public List<CriteriaFieldLayout> getCriteriaFieldLayout() {
        if (criteriaFieldLayout == null) {
            criteriaFieldLayout = new ArrayList<CriteriaFieldLayout>();
        }
        return this.criteriaFieldLayout;
    }

    /**
     * Gets the value of the resultFieldLayout property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the resultFieldLayout property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getResultFieldLayout().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ResultFieldLayout }
     * 
     * 
     */
    public List<ResultFieldLayout> getResultFieldLayout() {
        if (resultFieldLayout == null) {
            resultFieldLayout = new ArrayList<ResultFieldLayout>();
        }
        return this.resultFieldLayout;
    }

}
