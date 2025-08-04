//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.07.20 a las 10:52:29 PM COT 
//


package com.gacelaenvironment.project;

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
 *         &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="author" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="createdDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}DatabaseConnection"/>
 *         &lt;element ref="{}PropertyData" maxOccurs="unbounded"/>
 *         &lt;element ref="{}arquitectureId"/>
 *         &lt;element ref="{}solutionId"/>
 *         &lt;element ref="{}unSelectedGenerationIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}openedDiagramsOrder" maxOccurs="unbounded"/>
 *         &lt;element ref="{}activetedDiagram"/>
 *         &lt;element ref="{}activatedDiagramSimulation"/>
 *         &lt;element ref="{}inverseEngineUnselectedTables" maxOccurs="unbounded"/>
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
    "author",
    "createdDate",
    "description",
    "databaseConnection",
    "propertyData",
    "arquitectureId",
    "solutionId",
    "unSelectedGenerationIds",
    "openedDiagramsOrder",
    "activetedDiagram",
    "activatedDiagramSimulation",
    "inverseEngineUnselectedTables"
})
@XmlRootElement(name = "GacelaEnvironment")
public class GacelaEnvironment {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String author;
    @XmlElement(required = true)
    protected String createdDate;
    @XmlElement(required = true)
    protected String description;
    @XmlElement(name = "DatabaseConnection", required = true)
    protected DatabaseConnection databaseConnection;
    @XmlElement(name = "PropertyData", required = true)
    protected List<PropertyData> propertyData;
    @XmlElement(required = true)
    protected String arquitectureId;
    @XmlElement(required = true)
    protected String solutionId;
    @XmlElement(required = true)
    protected List<String> unSelectedGenerationIds;
    @XmlElement(required = true)
    protected List<String> openedDiagramsOrder;
    @XmlElement(required = true)
    protected String activetedDiagram;
    protected boolean activatedDiagramSimulation;
    @XmlElement(required = true)
    protected List<String> inverseEngineUnselectedTables;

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
     * Obtiene el valor de la propiedad author.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Define el valor de la propiedad author.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthor(String value) {
        this.author = value;
    }

    /**
     * Obtiene el valor de la propiedad createdDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreatedDate() {
        return createdDate;
    }

    /**
     * Define el valor de la propiedad createdDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreatedDate(String value) {
        this.createdDate = value;
    }

    /**
     * Obtiene el valor de la propiedad description.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Define el valor de la propiedad description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Obtiene el valor de la propiedad databaseConnection.
     * 
     * @return
     *     possible object is
     *     {@link DatabaseConnection }
     *     
     */
    public DatabaseConnection getDatabaseConnection() {
        return databaseConnection;
    }

    /**
     * Define el valor de la propiedad databaseConnection.
     * 
     * @param value
     *     allowed object is
     *     {@link DatabaseConnection }
     *     
     */
    public void setDatabaseConnection(DatabaseConnection value) {
        this.databaseConnection = value;
    }

    /**
     * Gets the value of the propertyData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the propertyData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPropertyData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PropertyData }
     * 
     * 
     */
    public List<PropertyData> getPropertyData() {
        if (propertyData == null) {
            propertyData = new ArrayList<PropertyData>();
        }
        return this.propertyData;
    }

    /**
     * Obtiene el valor de la propiedad arquitectureId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getArquitectureId() {
        return arquitectureId;
    }

    /**
     * Define el valor de la propiedad arquitectureId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setArquitectureId(String value) {
        this.arquitectureId = value;  
    }

    /**
     * Obtiene el valor de la propiedad solutionId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionId() {
        return solutionId;
    }

    /**
     * Define el valor de la propiedad solutionId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionId(String value) {
        this.solutionId = value;
    }

    /**
     * Gets the value of the unSelectedGenerationIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the unSelectedGenerationIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUnSelectedGenerationIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getUnSelectedGenerationIds() {
        if (unSelectedGenerationIds == null) {
            unSelectedGenerationIds = new ArrayList<String>();
        }
        return this.unSelectedGenerationIds;
    }

    /**
     * Gets the value of the openedDiagramsOrder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the openedDiagramsOrder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOpenedDiagramsOrder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getOpenedDiagramsOrder() {
        if (openedDiagramsOrder == null) {
            openedDiagramsOrder = new ArrayList<String>();
        }
        return this.openedDiagramsOrder;
    }

    /**
     * Obtiene el valor de la propiedad activetedDiagram.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActivetedDiagram() {
        return activetedDiagram;
    }

    /**
     * Define el valor de la propiedad activetedDiagram.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActivetedDiagram(String value) {
        this.activetedDiagram = value;
    }

    /**
     * Obtiene el valor de la propiedad activatedDiagramSimulation.
     * 
     */
    public boolean isActivatedDiagramSimulation() {
        return activatedDiagramSimulation;
    }

    /**
     * Define el valor de la propiedad activatedDiagramSimulation.
     * 
     */
    public void setActivatedDiagramSimulation(boolean value) {
        this.activatedDiagramSimulation = value;
    }

    /**
     * Gets the value of the inverseEngineUnselectedTables property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the inverseEngineUnselectedTables property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInverseEngineUnselectedTables().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getInverseEngineUnselectedTables() {
        if (inverseEngineUnselectedTables == null) {
            inverseEngineUnselectedTables = new ArrayList<String>();
        }
        return this.inverseEngineUnselectedTables;
    }

}
